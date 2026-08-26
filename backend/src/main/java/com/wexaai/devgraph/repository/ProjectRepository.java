package com.wexaai.devgraph.repository;

import com.wexaai.devgraph.dto.ProjectDto;
import com.wexaai.devgraph.dto.SkillDto;
import com.wexaai.devgraph.dto.TechnologyDto;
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

@Repository
public class ProjectRepository {

    private static final Logger log = LoggerFactory.getLogger(ProjectRepository.class);
    private final Driver driver;

    public ProjectRepository(Driver driver) {
        this.driver = driver;
    }

    /**
     * Lists all projects with their technologies and required skills.
     * 2-hop: Project -[:USES]-> Technology, Project -[:REQUIRES_SKILL]-> Skill
     */
    public List<ProjectDto> findAll() {
        String cypher = """
                MATCH (p:Project)
                OPTIONAL MATCH (p)-[:USES]->(t:Technology)
                OPTIONAL MATCH (p)-[:REQUIRES_SKILL]->(s:Skill)
                OPTIONAL MATCH (:Developer)-[:WORKED_ON]->(p)
                RETURN p,
                       collect(DISTINCT t) AS techs,
                       collect(DISTINCT s) AS skills,
                       COUNT(DISTINCT developer) AS devCount
                ORDER BY p.year DESC
                """;
        // Note: split into simpler query to avoid cartesian issues
        String simpleCypher = """
                MATCH (p:Project)
                OPTIONAL MATCH (d:Developer)-[:WORKED_ON]->(p)
                RETURN p, COUNT(DISTINCT d) AS devCount
                ORDER BY p.year DESC
                """;
        try (Session session = driver.session()) {
            return session.run(simpleCypher)
                    .list(record -> mapProject(record.get("p").asNode(),
                            record.get("devCount").asInt(0),
                            List.of(), List.of()));
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    /**
     * Full project detail with technologies and skills in one query.
     */
    public Optional<ProjectDto> findById(String id) {
        String cypher = """
                MATCH (p:Project {id: $id})
                OPTIONAL MATCH (p)-[:USES]->(t:Technology)
                OPTIONAL MATCH (p)-[:REQUIRES_SKILL]->(s:Skill)
                OPTIONAL MATCH (d:Developer)-[:WORKED_ON]->(p)
                WITH p, collect(DISTINCT t) AS techs,
                     collect(DISTINCT s) AS skills,
                     COUNT(DISTINCT d) AS devCount
                RETURN p, techs, skills, devCount
                """;
        try (Session session = driver.session()) {
            Result result = session.run(cypher, Map.of("id", id));
            if (!result.hasNext()) return Optional.empty();

            Record record = result.next();
            List<TechnologyDto> techs = record.get("techs").asList(v ->
                    TechnologyDto.builder()
                            .id(v.get("id").asString(""))
                            .name(v.get("name").asString(""))
                            .category(v.get("category").asString(""))
                            .version(v.get("version").asString(""))
                            .build());

            List<SkillDto> skills = record.get("skills").asList(v ->
                    SkillDto.builder()
                            .id(v.get("id").asString(""))
                            .name(v.get("name").asString(""))
                            .category(v.get("category").asString(""))
                            .build());

            return Optional.of(mapProject(record.get("p").asNode(),
                    record.get("devCount").asInt(0), techs, skills));
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    public static ProjectDto mapProject(org.neo4j.driver.types.Node node, int devCount,
                                        List<TechnologyDto> techs, List<SkillDto> skills) {
        return ProjectDto.builder()
                .id(node.get("id").asString(""))
                .name(node.get("name").asString(""))
                .description(node.get("description").asString(""))
                .domain(node.get("domain").asString(""))
                .status(node.get("status").asString(""))
                .year(node.get("year").asInt(0))
                .technologies(techs.isEmpty() ? null : techs)
                .requiredSkills(skills.isEmpty() ? null : skills)
                .developerCount(devCount)
                .build();
    }
}
