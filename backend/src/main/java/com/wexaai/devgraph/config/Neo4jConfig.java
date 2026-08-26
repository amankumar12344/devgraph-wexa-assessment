package com.wexaai.devgraph.config;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Config;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

/**
 * Neo4j / CognoDB driver configuration.
 */
@Configuration
public class Neo4jConfig {

    private static final Logger log = LoggerFactory.getLogger(Neo4jConfig.class);

    @Value("${cognodb.uri}")
    private String uri;

    @Value("${cognodb.username}")
    private String username;

    @Value("${cognodb.password}")
    private String password;

    @Value("${cognodb.pool.max-connection-pool-size:10}")
    private int maxPoolSize;

    @Value("${cognodb.pool.connection-timeout-ms:5000}")
    private long connectionTimeoutMs;

    @Bean
    public Driver neo4jDriver() {
        log.info("Initialising CognoDB connection → {}", uri);

        Config config = Config.builder()
                .withMaxConnectionPoolSize(maxPoolSize)
                .withConnectionTimeout(connectionTimeoutMs, TimeUnit.MILLISECONDS)
                .withConnectionAcquisitionTimeout(10, TimeUnit.SECONDS)
                .withConnectionLivenessCheckTimeout(1, TimeUnit.SECONDS)
                .withMaxConnectionLifetime(10, TimeUnit.MINUTES)
                .build();

        Driver driver = GraphDatabase.driver(uri, AuthTokens.basic(username, password), config);

        try {
            driver.verifyConnectivity();
            log.info("✅ CognoDB connection established successfully → {}", uri);
        } catch (Exception e) {
            log.error("❌ CognoDB connection failed → {}. Reason: {}", uri, e.getMessage());
        }

        return driver;
    }
}
