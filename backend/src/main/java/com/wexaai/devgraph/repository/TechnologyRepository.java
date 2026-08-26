package com.wexaai.devgraph.repository;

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

import java.util.List;
import java.util.Map;

@Repository
public class TechnologyRepository {

    private static final Logger log = LoggerFactory.getLogger(TechnologyRepository.class);
    private final Driver driver;

    public TechnologyRepository(Driver driver) {
        this.driver = driver;
    }

    /**
     * All technologies with project count aggregated via USES edges.
     */
    public List<TechnologyDto> findAll() {
        String cypher = """
                MATCH (t:Technology)
                OPTIONAL MATCH (p:Project)-[:USES]->(t)
                RETURN t, COUNT(p) AS projCount
                ORDER BY projCount DESC, t.name
                """;
        try (Session session = driver.session()) {
            return session.run(cypher)
                    .list(record -> mapTech(record.get("t").asNode(),
                            record.get("projCount").asInt(0)));
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    /**
     * Top N technologies by project usage — for dashboard widget.
     */
    public List<TechnologyDto> findTopTechnologies(int limit) {
        String cypher = """
                MATCH (:Project)-[:USES]->(t:Technology)
                RETURN t, COUNT(*) AS projCount
                ORDER BY projCount DESC
                LIMIT $limit
                """;
        try (Session session = driver.session()) {
            return session.run(cypher, Map.of("limit", limit))
                    .list(record -> mapTech(record.get("t").asNode(),
                            record.get("projCount").asInt(0)));
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable", e);
        }
    }

    public static TechnologyDto mapTech(org.neo4j.driver.types.Node node, int projectCount) {
        return TechnologyDto.builder()
                .id(node.get("id").asString(""))
                .name(node.get("name").asString(""))
                .category(node.get("category").asString(""))
                .version(node.get("version").asString(""))
                .projectCount(projectCount)
                .build();
    }
}
