package example.micronaut

import org.testcontainers.postgresql.PostgreSQLContainer

import scala.jdk.CollectionConverters.*

object PostgreSQL:

  private lazy val postgres =
    val container = PostgreSQLContainer("postgres:15.2-alpine")
    container.start()
    container

  def properties: java.util.Map[String, String] =
    Map(
      "jpa.default.entity-scan.packages" -> "example.micronaut.entities",
      "jpa.default.properties.hibernate.hbm2ddl.auto" -> "update",
      "datasources.default.db-type" -> "postgres",
      "datasources.default.dialect" -> "POSTGRES",
      "datasources.default.driver-class-name" -> "org.postgresql.Driver",
      "datasources.default.url" -> postgres.getJdbcUrl,
      "datasources.default.username" -> postgres.getUsername,
      "datasources.default.password" -> postgres.getPassword
    ).asJava
