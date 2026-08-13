package com.haier.voice.config;

import jakarta.annotation.Resource;
import org.neo4j.cypherdsl.core.renderer.Configuration;
import org.neo4j.cypherdsl.core.renderer.Dialect;
import org.neo4j.driver.Driver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.data.neo4j.core.DatabaseSelection;
import org.springframework.data.neo4j.core.DatabaseSelectionProvider;

/**
 * neo4j配置
 * Created by lishicheng on 2025/7/16
 */
@org.springframework.context.annotation.Configuration
public class Neo4jConfig {
    /**
     * Neo4j version-aware database selector.
     * <p>
     * This is only needed for applications running with both Neo4j versions 3 (where multitenancy is not available) and 4.
     * <p>
     * Ideally, one would run instead (where driver is an instance of org.neo4j.driver.Driver):
     * <code>
     * String neo4jVersion = driver.session().run("RETURN 1").consume().server().version();
     * </code>
     * ... but this requires permissions that the user configured by default does not have.
     *
     * @param database the configured database name
     * @return DatabaseSelection the corresponding database name for Neo4j 4+ or undefined otherwise
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(Neo4jConfig.class);

    @Resource
    private Driver driver;

    @Bean
    DatabaseSelectionProvider databaseSelectionProvider(@Value("${spring.data.neo4j.database}") String database) {
        return () -> DatabaseSelection.byName(database);
    }

    @Bean
    Configuration cypherDslConfiguration() {
        return Configuration.newConfig()
                .withDialect(Dialect.NEO4J_5).build();
    }
}
