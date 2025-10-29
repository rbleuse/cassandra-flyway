package com.example.cassandra_flyway

import org.springframework.boot.test.util.TestPropertyValues
import org.springframework.context.ApplicationContextInitializer
import org.springframework.context.ConfigurableApplicationContext
import org.testcontainers.cassandra.CassandraContainer
import org.testcontainers.utility.DockerImageName

object CassandraContainerInitializer : ApplicationContextInitializer<ConfigurableApplicationContext> {

    private val cassandraContainer: CassandraContainer = CassandraContainer(DockerImageName.parse("cassandra:4.1")).withInitScript("init.cql")

    override fun initialize(applicationContext: ConfigurableApplicationContext) {
        cassandraContainer.start()

        val contactPoint = "localhost:${cassandraContainer.getMappedPort(9042)}"
        val flywayUrl =
            "jdbc:cassandra://$contactPoint/test?localdatacenter=${cassandraContainer.localDatacenter}"

        TestPropertyValues.of(
            mapOf(
                "spring.cassandra.contact-points" to contactPoint,
                "spring.flyway.url" to flywayUrl,
            )
        ).applyTo(applicationContext.environment)
    }
}
