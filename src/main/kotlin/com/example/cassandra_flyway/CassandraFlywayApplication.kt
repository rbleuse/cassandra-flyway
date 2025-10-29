package com.example.cassandra_flyway

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class CassandraFlywayApplication

fun main(args: Array<String>) {
	runApplication<CassandraFlywayApplication>(*args)
}
