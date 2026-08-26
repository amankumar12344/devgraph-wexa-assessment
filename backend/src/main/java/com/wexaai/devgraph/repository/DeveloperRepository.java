package com.wexaai.devgraph.repository;

import com.wexaai.devgraph.dto.*;
import com.wexaai.devgraph.exception.DatabaseUnavailableException;
import org.neo4j.driver.Driver;
import org.neo4j.driver.Record;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import org.neo4j.driver.Value;
import org.neo4j.driver.exceptions.ServiceUnavailableException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.*;

/**
 * Developer repository — owns all Cypher queries related to Developer nodes.
 *
 * Design rules enforced here:
 * 1. Every query is parameterised (Map.of("param", value))
 * 2. No Cypher string concatenation from user input
 * 3. All mapping from Value → DTO happens here, not in Service
 * 4. ServiceUnavailableException is caught and re-thrown as our domain exception
 */
@Repository
public class DeveloperRepository {

    private static final Logger log = LoggerFactory.getLogger(DeveloperRepository.class);
    private final Driver driver;

    public DeveloperRepository(Driver driver) {
        this.driver = driver;
    }

    // ── List & Search ──────────────────────────────────────────────────────

    /**
     * Returns all developers ordered by experience descending.
     * Simple 1-node MATCH — baseline connectivity check.
     */
    public List<DeveloperDto> findAll() {
        String cypher = """
                MATCH (d:Developer)
                RETURN d
                ORDER BY d.experienceYears DESC
                """;
        try (Session session = driver.session()) {
            return session.run(cypher)
                    .list(record -> mapDeveloper(record.get("d").asNode()));
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    /**
     * Case-insensitive name/title search using CONTAINS.
     * Parameterised — no injection risk.
     *
     * Interview note: For production, we'd use CognoDB's full-text index
     * (CREATE FULLTEXT INDEX) for O(log n) lookups. CONTAINS performs a
     * linear scan — acceptable for this dataset size.
     */
    public List<DeveloperDto> search(String query) {
        String cypher = """
                MATCH (d:Developer)
                WHERE toLower(d.name) CONTAINS toLower($query)
                   OR toLower(d.title) CONTAINS toLower($query)
                   OR toLower(d.location) CONTAINS toLower($query)
                RETURN d
                ORDER BY d.name
                LIMIT 20
                """;
        try (Session session = driver.session()) {
            return session.run(cypher, Map.of("query", query))
                    .list(record -> mapDeveloper(record.get("d").asNode()));
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    /**
     * Filter developers by skill name (exact, case-insensitive).
     * 1-hop: Developer -[:HAS_SKILL]-> Skill
     */
    public List<DeveloperDto> findBySkill(String skillName) {
        String cypher = """
                MATCH (d:Developer)-[:HAS_SKILL]->(s:Skill)
                WHERE toLower(s.name) = toLower($skillName)
                RETURN d
                ORDER BY d.experienceYears DESC
                """;
        try (Session session = driver.session()) {
            return session.run(cypher, Map.of("skillName", skillName))
                    .list(record -> mapDeveloper(record.get("d").asNode()));
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    /**
     * Filter developers by technology (2-hop: Developer → Project → Technology).
     * Interview note: This traversal is natural in graph but requires two JOINs in SQL.
     */
    public List<DeveloperDto> findByTechnology(String techName) {
        String cypher = """
                MATCH (d:Developer)-[:WORKED_ON]->(:Project)-[:USES]->(t:Technology)
                WHERE toLower(t.name) = toLower($techName)
                RETURN DISTINCT d
                ORDER BY d.experienceYears DESC
                """;
        try (Session session = driver.session()) {
            return session.run(cypher, Map.of("techName", techName))
                    .list(record -> mapDeveloper(record.get("d").asNode()));
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    // ── Single Developer ───────────────────────────────────────────────────

    public Optional<DeveloperDto> findById(String id) {
        String cypher = "MATCH (d:Developer {id: $id}) RETURN d";
        try (Session session = driver.session()) {
            Result result = session.run(cypher, Map.of("id", id));
            if (result.hasNext()) {
                return Optional.of(mapDeveloper(result.next().get("d").asNode()));
            }
            return Optional.empty();
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    // ── Full Profile (multi-OPTIONAL MATCH, single query) ─────────────────

    /**
     * Retrieves the developer's complete 1-hop graph neighbourhood in ONE query.
     *
     * Pattern:
     *   Developer -[:HAS_SKILL]->   Skill
     *   Developer -[:WORKED_ON]->   Project
     *   Developer -[:WORKED_AT]->   Company
     *
     * Interview note: OPTIONAL MATCH means we still get the developer node
     * even if they have no skills, projects, or companies (defensive coding).
     * All three branches return in a single Bolt round-trip.
     */
    public Optional<DeveloperProfileDto> findFullProfile(String id) {
        String cypher = """
                MATCH (d:Developer {id: $id})
                OPTIONAL MATCH (d)-[hs:HAS_SKILL]->(s:Skill)
                OPTIONAL MATCH (d)-[wo:WORKED_ON]->(p:Project)
                OPTIONAL MATCH (d)-[wa:WORKED_AT]->(c:Company)
                RETURN d,
                       collect(DISTINCT {skill: s, rel: hs})  AS skillData,
                       collect(DISTINCT {project: p, rel: wo}) AS projectData,
                       collect(DISTINCT {company: c, rel: wa}) AS companyData
                """;
        try (Session session = driver.session()) {
            Result result = session.run(cypher, Map.of("id", id));
            if (!result.hasNext()) return Optional.empty();

            Record record = result.next();
            DeveloperDto dev = mapDeveloper(record.get("d").asNode());

            List<DeveloperProfileDto.SkillWithProficiencyDto> skills = new ArrayList<>();
            for (Value item : record.get("skillData").values()) {
                Value skillNode = item.get("skill");
                Value relNode   = item.get("rel");
                if (skillNode.isNull()) continue;
                skills.add(DeveloperProfileDto.SkillWithProficiencyDto.builder()
                        .id(skillNode.get("id").asString(""))
                        .name(skillNode.get("name").asString(""))
                        .category(skillNode.get("category").asString(""))
                        .level(skillNode.get("level").asString(""))
                        .proficiency(relNode.get("proficiency").asInt(0))
                        .yearsUsed(relNode.get("yearsUsed").asInt(0))
                        .endorsements(relNode.get("endorsements").asInt(0))
                        .build());
            }

            List<DeveloperProfileDto.ProjectWithRoleDto> projects = new ArrayList<>();
            for (Value item : record.get("projectData").values()) {
                Value projNode = item.get("project");
                Value relNode  = item.get("rel");
                if (projNode.isNull()) continue;
                projects.add(DeveloperProfileDto.ProjectWithRoleDto.builder()
                        .id(projNode.get("id").asString(""))
                        .name(projNode.get("name").asString(""))
                        .description(projNode.get("description").asString(""))
                        .domain(projNode.get("domain").asString(""))
                        .status(projNode.get("status").asString(""))
                        .year(projNode.get("year").asInt(0))
                        .role(relNode.get("role").asString(""))
                        .contribution(relNode.get("contribution").asString(""))
                        .build());
            }

            List<DeveloperProfileDto.CompanyWithTenureDto> companies = new ArrayList<>();
            for (Value item : record.get("companyData").values()) {
                Value compNode = item.get("company");
                Value relNode  = item.get("rel");
                if (compNode.isNull()) continue;
                companies.add(DeveloperProfileDto.CompanyWithTenureDto.builder()
                        .id(compNode.get("id").asString(""))
                        .name(compNode.get("name").asString(""))
                        .industry(compNode.get("industry").asString(""))
                        .location(compNode.get("location").asString(""))
                        .size(compNode.get("size").asString(""))
                        .startYear(relNode.get("startYear").asInt(0))
                        .endYear(relNode.get("endYear").isNull() ? null : relNode.get("endYear").asInt())
                        .employmentType(relNode.get("employmentType").asString(""))
                        .build());
            }

            return Optional.of(DeveloperProfileDto.builder()
                    .developer(dev)
                    .skills(skills)
                    .projects(projects)
                    .companies(companies)
                    .skillCount(skills.size())
                    .projectCount(projects.size())
                    .companyCount(companies.size())
                    .build());
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    // ── Skill Discovery (2-hop gap analysis) ──────────────────────────────

    /**
     * Discover skills the developer DOESN'T have yet, surfaced through
     * the REQUIRES_SKILL edges of projects they've worked on.
     *
     * 2-hop pattern:
     *   Developer -[:WORKED_ON]-> Project -[:REQUIRES_SKILL]-> Skill
     *   WHERE NOT Developer -[:HAS_SKILL]-> Skill
     *
     * Interview note: This is a "negative pattern" query — finding nodes
     * that are NOT connected. In SQL this requires a NOT EXISTS subquery or
     * LEFT JOIN with NULL check. In Cypher it's a single WHERE NOT clause.
     */
    public List<DeveloperProfileDto.DiscoveredSkillDto> findDiscoveredSkills(String developerId) {
        String cypher = """
                MATCH (d:Developer {id: $id})-[:WORKED_ON]->(p:Project)-[:REQUIRES_SKILL]->(s:Skill)
                WHERE NOT (d)-[:HAS_SKILL]->(s)
                RETURN DISTINCT s.id AS skillId,
                               s.name AS skillName,
                               s.category AS category,
                               p.name AS discoveredVia
                ORDER BY s.category, s.name
                """;
        try (Session session = driver.session()) {
            return session.run(cypher, Map.of("id", developerId))
                    .list(record -> DeveloperProfileDto.DiscoveredSkillDto.builder()
                            .skillId(record.get("skillId").asString(""))
                            .skillName(record.get("skillName").asString(""))
                            .category(record.get("category").asString(""))
                            .discoveredViaProject(record.get("discoveredVia").asString(""))
                            .build());
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    // ── Similar Developer Recommendation (3-hop) ──────────────────────────

    /**
     * Finds developers similar to the target developer, ranked by a
     * composite score: (sharedSkills * 2) + sharedTechnologies.
     *
     * 3-hop pattern:
     *   target -[:HAS_SKILL]-> Skill <-[:HAS_SKILL]- candidate      (skill overlap)
     *   target -[:WORKED_ON]-> Project -[:USES]-> Tech               (tech usage)
     *            <- these same Techs are used by candidate's projects (tech overlap)
     *
     * Interview note: The WITH clause between the two MATCH patterns
     * acts as an aggregation checkpoint — we count shared skills first,
     * then join in tech overlap. This prevents Cartesian explosion.
     */
    public List<SimilarDeveloperDto> findSimilarDevelopers(String developerId, int limit) {
        String cypher = """
                MATCH (target:Developer {id: $id})-[:HAS_SKILL]->(s:Skill)<-[:HAS_SKILL]-(candidate:Developer)
                WHERE target <> candidate
                WITH target, candidate,
                     COUNT(DISTINCT s) AS sharedSkills,
                     COLLECT(DISTINCT s.name) AS sharedSkillNames
                
                OPTIONAL MATCH (target)-[:WORKED_ON]->(:Project)-[:USES]->(tech:Technology)
                               <-[:USES]-(:Project)<-[:WORKED_ON]-(candidate)
                WITH candidate, sharedSkills, sharedSkillNames,
                     COUNT(DISTINCT tech) AS sharedTech,
                     COLLECT(DISTINCT tech.name) AS sharedTechNames
                
                RETURN candidate,
                       sharedSkills,
                       sharedTech,
                       sharedSkillNames,
                       sharedTechNames,
                       (sharedSkills * 2 + sharedTech) AS score
                ORDER BY score DESC
                LIMIT $limit
                """;
        try (Session session = driver.session()) {
            return session.run(cypher, Map.of("id", developerId, "limit", limit))
                    .list(record -> {
                        DeveloperDto dev = mapDeveloper(record.get("candidate").asNode());
                        return SimilarDeveloperDto.builder()
                                .developer(dev)
                                .sharedSkills(record.get("sharedSkills").asInt(0))
                                .sharedTechnologies(record.get("sharedTech").asInt(0))
                                .score(record.get("score").asInt(0))
                                .sharedSkillNames(record.get("sharedSkillNames").asList(Value::asString))
                                .sharedTechNames(record.get("sharedTechNames").asList(Value::asString))
                                .build();
                    });
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    // ── Collaborators ─────────────────────────────────────────────────────

    /**
     * Returns direct collaborators and 2nd-degree connections.
     * Pattern: Developer -[:COLLABORATED_WITH]-> Developer -[:COLLABORATED_WITH]-> Developer
     *
     * 'depth' parameter controls 1 or 2 hops.
     */
    public List<DeveloperDto> findCollaborators(String developerId) {
        String cypher = """
                MATCH (d:Developer {id: $id})-[:COLLABORATED_WITH*1..2]-(collaborator:Developer)
                WHERE d <> collaborator
                RETURN DISTINCT collaborator
                ORDER BY collaborator.name
                """;
        try (Session session = driver.session()) {
            return session.run(cypher, Map.of("id", developerId))
                    .list(record -> mapDeveloper(record.get("collaborator").asNode()));
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    // ── Mapping ───────────────────────────────────────────────────────────

    public static DeveloperDto mapDeveloper(org.neo4j.driver.types.Node node) {
        return DeveloperDto.builder()
                .id(node.get("id").asString(""))
                .name(node.get("name").asString(""))
                .title(node.get("title").asString(""))
                .experienceYears(node.get("experienceYears").asInt(0))
                .location(node.get("location").asString(""))
                .email(node.get("email").asString(""))
                .bio(node.get("bio").asString(""))
                .githubHandle(node.get("githubHandle").asString(""))
                .avatarUrl(node.get("avatarUrl").asString(""))
                .build();
    }
}
