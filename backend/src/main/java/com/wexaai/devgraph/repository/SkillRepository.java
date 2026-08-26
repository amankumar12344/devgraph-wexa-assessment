package com.wexaai.devgraph.repository;

import com.wexaai.devgraph.dto.SkillDto;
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

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class SkillRepository {

    private static final Logger log = LoggerFactory.getLogger(SkillRepository.class);
    private final Driver driver;

    public SkillRepository(Driver driver) {
        this.driver = driver;
    }

    /**
     * Lists all skills with a developer count aggregated via HAS_SKILL edges.
     * Single query with aggregation — no N+1 problem.
     */
    public List<SkillDto> findAll() {
        String cypher = """
                MATCH (s:Skill)
                OPTIONAL MATCH (d:Developer)-[:HAS_SKILL]->(s)
                RETURN s, COUNT(d) AS devCount
                ORDER BY devCount DESC, s.name
                """;
        try (Session session = driver.session()) {
            return session.run(cypher)
                    .list(record -> mapSkill(record.get("s").asNode(),
                            record.get("devCount").asInt(0)));
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    /**
     * Top N skills by developer count — used on dashboard.
     */
    public List<SkillDto> findTopSkills(int limit) {
        String cypher = """
                MATCH (s:Skill)<-[:HAS_SKILL]-(d:Developer)
                RETURN s, COUNT(d) AS devCount
                ORDER BY devCount DESC
                LIMIT $limit
                """;
        try (Session session = driver.session()) {
            return session.run(cypher, Map.of("limit", limit))
                    .list(record -> mapSkill(record.get("s").asNode(),
                            record.get("devCount").asInt(0)));
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    public Optional<SkillDto> findById(String id) {
        String cypher = """
                MATCH (s:Skill {id: $id})
                OPTIONAL MATCH (d:Developer)-[:HAS_SKILL]->(s)
                RETURN s, COUNT(d) AS devCount
                """;
        try (Session session = driver.session()) {
            Result result = session.run(cypher, Map.of("id", id));
            if (result.hasNext()) {
                Record record = result.next();
                return Optional.of(mapSkill(record.get("s").asNode(),
                        record.get("devCount").asInt(0)));
            }
            return Optional.empty();
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    public static SkillDto mapSkill(org.neo4j.driver.types.Node node, int devCount) {
        return SkillDto.builder()
                .id(node.get("id").asString(""))
                .name(node.get("name").asString(""))
                .category(node.get("category").asString(""))
                .level(node.get("level").asString(""))
                .developerCount(devCount)
                .build();
    }
}
