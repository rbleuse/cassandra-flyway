package com.example.cassandra_flyway

import com.datastax.oss.driver.api.core.CqlSession
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.ContextConfiguration

@SpringBootTest
@ContextConfiguration(initializers = [CassandraContainerInitializer::class])
class CassandraFlywayApplicationTests @Autowired constructor(
	private val cqlSession: CqlSession
) {
	@Test
	fun testFlyway() {
		cqlSession.execute("select * from users").map {
			println(it)
		}
	}
}
