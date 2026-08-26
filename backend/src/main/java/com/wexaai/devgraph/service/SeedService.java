package com.wexaai.devgraph.service;

import com.wexaai.devgraph.exception.DatabaseUnavailableException;
import org.neo4j.driver.Driver;
import org.neo4j.driver.Session;
import org.neo4j.driver.exceptions.ServiceUnavailableException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Seed service — parses and runs seed.cypher on demand.
 */
@Service
public class SeedService {

    private static final Logger log = LoggerFactory.getLogger(SeedService.class);
    private final Driver driver;

    public SeedService(Driver driver) {
        this.driver = driver;
    }

    public Map<String, Object> seedDatabase() {
        log.info("Starting database seed operation...");
        List<String> statements = loadSeedStatements();
        int success = 0;
        int failed = 0;
        List<String> errors = new ArrayList<>();

        try (Session session = driver.session()) {
            for (String statement : statements) {
                if (statement.isBlank()) continue;
                try {
                    session.run(statement);
                    success++;
                } catch (Exception e) {
                    failed++;
                    errors.add(statement.substring(0, Math.min(80, statement.length())) + "... → " + e.getMessage());
                    log.warn("Seed statement failed: {}", e.getMessage());
                }
            }
        } catch (ServiceUnavailableException e) {
            throw new DatabaseUnavailableException("CognoDB is unavailable for seeding", e);
        }

        log.info("Seed complete — {} succeeded, {} failed", success, failed);
        return Map.of(
                "status", failed == 0 ? "SUCCESS" : "PARTIAL",
                "statementsRun", success,
                "failed", failed,
                "errors", errors
        );
    }

    private List<String> loadSeedStatements() {
        try {
            ClassPathResource resource = new ClassPathResource("seed/seed.cypher");
            String content = resource.getContentAsString(StandardCharsets.UTF_8);

            // Split on semicolons and strip comment lines
            return Arrays.stream(content.split(";"))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .filter(s -> !s.startsWith("//"))
                    .map(s -> {
                        // Remove inline comment lines within a statement
                        return Arrays.stream(s.split("\n"))
                                .filter(line -> !line.strip().startsWith("//"))
                                .reduce("", (a, b) -> a + "\n" + b)
                                .trim();
                    })
                    .filter(s -> !s.isBlank())
                    .toList();
        } catch (IOException e) {
            log.error("Failed to load seed file: {}", e.getMessage());
            throw new RuntimeException("Could not load seed.cypher", e);
        }
    }
}
