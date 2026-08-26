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
 * Graph repository — owns the complex multi-hop traversal queries:
 * 1. Graph visualisation data (nodes + edges for react-force-graph)
 * 2. Global cross-entity search
 * 3. Dashboard aggregation stats
 * 4. The "relationally-awkward" query demo
 */
@Repository
public class GraphRepository {

    private static final Logger log = LoggerFactory.getLogger(GraphRepository.class);
    private final Driver driver;

    public GraphRepository(Driver driver) {
        this.driver = driver;
    }

    // ── Database Health ────────────────────────────────────────────────────

    public boolean isHealthy() {
        try {
            driver.verifyConnectivity();
            return true;
        } catch (Exception e) {
            log.warn("CognoDB health check failed: {}", e.getMessage());
            return false;
        }
    }

    // ── Dashboard Stats ────────────────────────────────────────────────────

    /**
     * Aggregates all counts in minimal round-trips.
     * Returns total node counts per label using UNION ALL style counting.
     */
    public Map<String, Long> getDashboardCounts() {
        String cypher = """
                OPTIONAL MATCH (d:Developer) WITH COUNT(d) AS devCount
                OPTIONAL MATCH (s:Skill)     WITH devCount, COUNT(s) AS skillCount
                OPTIONAL MATCH (p:Project)   WITH devCount, skillCount, COUNT(p) AS projCount
                OPTIONAL MATCH (t:Technology) WITH devCount, skillCount, projCount, COUNT(t) AS techCount
                OPTIONAL MATCH (c:Company)   WITH devCount, skillCount, projCount, techCount, COUNT(c) AS compCount
                RETURN devCount, skillCount, projCount, techCount, compCount
                """;
        try (Session session = driver.session()) {
            Result result = session.run(cypher);
            if (result.hasNext()) {
                Record r = result.next();
                return Map.of(
                        "developers",    r.get("devCount").asLong(0),
                        "skills",        r.get("skillCount").asLong(0),
                        "projects",      r.get("projCount").asLong(0),
                        "technologies",  r.get("techCount").asLong(0),
                        "companies",     r.get("compCount").asLong(0)
                );
            }
            return Map.of("developers", 0L, "skills", 0L, "projects", 0L,
                    "technologies", 0L, "companies", 0L);
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    /**
     * Count all relationships (edges) across the entire graph.
     */
    public long getTotalRelationships() {
        String cypher = "MATCH ()-[r]->() RETURN COUNT(r) AS total";
        try (Session session = driver.session()) {
            Result result = session.run(cypher);
            return result.hasNext() ? result.next().get("total").asLong(0) : 0L;
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    /**
     * Most connected developers — measured by total degree (in + out edges).
     * Interview note: Degree centrality is a natural graph metric.
     * In SQL, this requires counting rows across every association table.
     */
    public List<DeveloperDto> getMostConnectedDevelopers(int limit) {
        String cypher = """
                MATCH (d:Developer)
                WITH d, SIZE([(d)--() | 1]) AS degree
                RETURN d, degree
                ORDER BY degree DESC
                LIMIT $limit
                """;
        try (Session session = driver.session()) {
            return session.run(cypher, Map.of("limit", limit))
                    .list(record -> DeveloperRepository.mapDeveloper(record.get("d").asNode()));
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    // ── Graph Visualisation Data ───────────────────────────────────────────

    /**
     * Builds the full graph neighbourhood of a developer for visualisation.
     * Returns all nodes and edges within 2 hops of the focal developer.
     *
     * Hops explored:
     *   Developer → Skills (1-hop)
     *   Developer → Projects → Technologies (2-hop)
     *   Developer → Companies (1-hop)
     *   Developer → Collaborators (1-hop)
     *
     * Interview note: We deliberately limit to 2 hops to avoid overwhelming
     * the canvas. Unbounded graph traversal (MATCH (a)-[*]->(b)) can return
     * the entire graph — always bound traversal depth in production.
     */
    public GraphDataDto buildDeveloperGraph(String developerId) {
        String cypher = """
                MATCH (d:Developer {id: $id})
                
                OPTIONAL MATCH (d)-[hs:HAS_SKILL]->(s:Skill)
                OPTIONAL MATCH (d)-[wo:WORKED_ON]->(p:Project)
                OPTIONAL MATCH (p)-[uses:USES]->(t:Technology)
                OPTIONAL MATCH (d)-[wa:WORKED_AT]->(c:Company)
                OPTIONAL MATCH (d)-[cw:COLLABORATED_WITH]-(collab:Developer)
                
                RETURN d,
                       collect(DISTINCT {node: s, rel: hs, type: 'HAS_SKILL'})        AS skillData,
                       collect(DISTINCT {node: p, rel: wo, type: 'WORKED_ON'})        AS projectData,
                       collect(DISTINCT {node: t, rel: uses, type: 'USES', via: p.id}) AS techData,
                       collect(DISTINCT {node: c, rel: wa, type: 'WORKED_AT'})        AS companyData,
                       collect(DISTINCT {node: collab, rel: cw, type: 'COLLABORATED_WITH'}) AS collabData
                """;

        try (Session session = driver.session()) {
            Result result = session.run(cypher, Map.of("id", developerId));
            if (!result.hasNext()) return GraphDataDto.builder().nodes(List.of()).links(List.of()).build();

            Record record = result.next();
            List<GraphNodeDto> nodes = new ArrayList<>();
            List<GraphEdgeDto> edges = new ArrayList<>();

            // Focal developer node
            var devNode = record.get("d").asNode();
            String devId = devNode.get("id").asString();
            nodes.add(GraphNodeDto.builder()
                    .id(devId)
                    .label(devNode.get("name").asString(""))
                    .group("Developer")
                    .subtitle(devNode.get("title").asString(""))
                    .detail(devNode.get("location").asString(""))
                    .value(devNode.get("experienceYears").asInt(0))
                    .build());

            // Skills
            addGraphItems(record.get("skillData"), nodes, edges, devId, "Skill",
                    n -> n.get("category").asString(""), null);

            // Projects (intermediate nodes)
            Set<String> projectIds = new HashSet<>();
            for (Value item : record.get("projectData").values()) {
                Value projNode = item.get("node");
                if (projNode.isNull()) continue;
                String projId = projNode.get("id").asString();
                if (projectIds.add(projId)) {
                    nodes.add(GraphNodeDto.builder()
                            .id(projId)
                            .label(projNode.get("name").asString(""))
                            .group("Project")
                            .subtitle(projNode.get("domain").asString(""))
                            .detail(projNode.get("status").asString(""))
                            .build());
                    edges.add(GraphEdgeDto.builder()
                            .source(devId)
                            .target(projId)
                            .label("WORKED_ON")
                            .detail(item.get("rel").get("role").asString(""))
                            .build());
                }
            }

            // Technologies (attached to projects)
            Set<String> techIds = new HashSet<>();
            for (Value item : record.get("techData").values()) {
                Value techNode = item.get("node");
                if (techNode.isNull()) continue;
                String techId = techNode.get("id").asString();
                String viaProjectId = item.get("via").asString("");
                if (techIds.add(techId)) {
                    nodes.add(GraphNodeDto.builder()
                            .id(techId)
                            .label(techNode.get("name").asString(""))
                            .group("Technology")
                            .subtitle(techNode.get("category").asString(""))
                            .detail(techNode.get("version").asString(""))
                            .build());
                }
                if (!viaProjectId.isEmpty()) {
                    edges.add(GraphEdgeDto.builder()
                            .source(viaProjectId)
                            .target(techId)
                            .label("USES")
                            .build());
                }
            }

            // Companies
            addGraphItems(record.get("companyData"), nodes, edges, devId, "Company",
                    n -> n.get("industry").asString(""), null);

            // Collaborators
            addGraphItems(record.get("collabData"), nodes, edges, devId, "Developer",
                    n -> n.get("title").asString(""), "COLLABORATED_WITH");

            return GraphDataDto.builder()
                    .focalNodeId(devId)
                    .nodes(nodes)
                    .links(edges)
                    .nodeCount(nodes.size())
                    .linkCount(edges.size())
                    .build();
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    // ── Global Search ──────────────────────────────────────────────────────

    /**
     * Cross-entity search using UNION.
     * Searches developers, skills, projects, and technologies by name.
     *
     * Interview note: UNION in Cypher combines result sets from multiple
     * MATCH clauses — equivalent to SQL UNION ALL. Each branch returns the
     * same column signature: {id, name, entityType, subtitle}.
     */
    public List<SearchResultDto> globalSearch(String query) {
        String cypher = """
                MATCH (d:Developer)
                WHERE toLower(d.name) CONTAINS toLower($query)
                   OR toLower(d.title) CONTAINS toLower($query)
                RETURN d.id AS id, d.name AS name, 'Developer' AS entityType, d.title AS subtitle
                
                UNION
                
                MATCH (s:Skill)
                WHERE toLower(s.name) CONTAINS toLower($query)
                RETURN s.id AS id, s.name AS name, 'Skill' AS entityType, s.category AS subtitle
                
                UNION
                
                MATCH (p:Project)
                WHERE toLower(p.name) CONTAINS toLower($query)
                   OR toLower(p.description) CONTAINS toLower($query)
                RETURN p.id AS id, p.name AS name, 'Project' AS entityType, p.domain AS subtitle
                
                UNION
                
                MATCH (t:Technology)
                WHERE toLower(t.name) CONTAINS toLower($query)
                RETURN t.id AS id, t.name AS name, 'Technology' AS entityType, t.category AS subtitle
                
                LIMIT 30
                """;
        try (Session session = driver.session()) {
            return session.run(cypher, Map.of("query", query))
                    .list(record -> SearchResultDto.builder()
                            .id(record.get("id").asString(""))
                            .name(record.get("name").asString(""))
                            .entityType(record.get("entityType").asString(""))
                            .subtitle(record.get("subtitle").asString(""))
                            .build());
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    // ── Relationally-Awkward Query ─────────────────────────────────────────

    /**
     * THE key showcase query — demonstrating graph advantage over relational DBs.
     *
     * Finds developers who BOTH:
     *   (a) share skills with the target developer, AND
     *   (b) have worked on projects using technologies also used by the target developer
     *
     * Traversal path:
     *   target -[:HAS_SKILL]-> Skill <-[:HAS_SKILL]- candidate          (3 hops)
     *   target -[:WORKED_ON]-> Project -[:USES]-> Tech                  (3 hops)
     *            <- candidate's projects also USES the same Tech         (3 more hops)
     *
     * In SQL: 8 JOINs across 6 tables (developer_skills × 2, projects × 2,
     * project_technologies × 2, developers × 2) plus a HAVING clause.
     *
     * In Cypher: natural traversal, reads like English.
     */
    public AwkwardQueryResultDto runAwkwardQuery(String developerName) {
        String cypher = """
                MATCH (target:Developer)
                WHERE toLower(target.name) CONTAINS toLower($name)
                
                MATCH (target)-[:HAS_SKILL]->(s:Skill)<-[:HAS_SKILL]-(candidate:Developer)
                WHERE candidate <> target
                
                WITH target, candidate,
                     COUNT(DISTINCT s) AS sharedSkills,
                     COLLECT(DISTINCT s.name) AS skillOverlap
                
                MATCH (target)-[:WORKED_ON]->(:Project)-[:USES]->(tech:Technology)
                      <-[:USES]-(:Project)<-[:WORKED_ON]-(candidate)
                
                WITH target, candidate, sharedSkills, skillOverlap,
                     COUNT(DISTINCT tech) AS sharedTech,
                     COLLECT(DISTINCT tech.name) AS techOverlap
                
                WHERE sharedSkills > 0 AND sharedTech > 0
                
                RETURN target.name AS targetName, candidate,
                       sharedSkills, sharedTech, skillOverlap, techOverlap
                ORDER BY sharedSkills DESC, sharedTech DESC
                LIMIT 10
                """;
        try (Session session = driver.session()) {
            List<AwkwardQueryResultDto.OverlapResultDto> results = session
                    .run(cypher, Map.of("name", developerName))
                    .list(record -> AwkwardQueryResultDto.OverlapResultDto.builder()
                            .developer(DeveloperRepository.mapDeveloper(record.get("candidate").asNode()))
                            .sharedSkills(record.get("sharedSkills").asInt(0))
                            .sharedTechnologies(record.get("sharedTech").asInt(0))
                            .skillOverlap(record.get("skillOverlap").asList(Value::asString))
                            .techOverlap(record.get("techOverlap").asList(Value::asString))
                            .build());

            String targetName = results.isEmpty() ? developerName :
                    session.run("MATCH (d:Developer) WHERE toLower(d.name) CONTAINS toLower($n) RETURN d.name LIMIT 1",
                            Map.of("n", developerName))
                            .list(r -> r.get("d.name").asString(developerName))
                            .stream().findFirst().orElse(developerName);

            return AwkwardQueryResultDto.builder()
                    .targetDeveloper(developerName)
                    .queryDescription(
                            "Find developers who share skills with '" + developerName +
                            "' AND have worked on projects using technologies also used by '" + developerName + "'")
                    .whyGraphIsNatural(
                            "This query traverses 3 relationship hops in each direction. " +
                            "In a relational database it requires 8 JOIN operations across 6 tables " +
                            "(developer_skills ×2, developer_projects ×2, project_technologies ×2, plus subqueries). " +
                            "In Cypher, relationship paths are first-class — the query reads naturally " +
                            "as a path expression rather than a set of JOIN conditions.")
                    .results(results)
                    .build();
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    // ── Utility ────────────────────────────────────────────────────────────

    @FunctionalInterface
    private interface NodeSubtitleExtractor {
        String extract(Value node);
    }

    private void addGraphItems(Value dataList, List<GraphNodeDto> nodes, List<GraphEdgeDto> edges,
                                String sourceId, String group, NodeSubtitleExtractor subtitleFn,
                                String overrideLabel) {
        Set<String> seen = new HashSet<>();
        for (Value item : dataList.values()) {
            Value nodeVal = item.get("node");
            if (nodeVal.isNull()) continue;
            String nodeId = nodeVal.get("id").asString();
            if (seen.add(nodeId)) {
                nodes.add(GraphNodeDto.builder()
                        .id(nodeId)
                        .label(nodeVal.get("name").asString(""))
                        .group(group)
                        .subtitle(subtitleFn.extract(nodeVal))
                        .build());
            }
            String relLabel = overrideLabel != null ? overrideLabel : item.get("type").asString("REL");
            edges.add(GraphEdgeDto.builder()
                    .source(sourceId)
                    .target(nodeId)
                    .label(relLabel)
                    .build());
        }
    }
}
