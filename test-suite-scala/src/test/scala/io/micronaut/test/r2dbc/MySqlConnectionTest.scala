package io.micronaut.test.r2dbc

import io.micronaut.context.annotation.Property
import io.micronaut.test.annotation.Sql
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import io.micronaut.test.support.TestPropertyProvider
import io.r2dbc.spi.{Connection, ConnectionFactory}
import jakarta.inject.Inject
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.{Test, TestInstance}
import org.testcontainers.junit.jupiter.Testcontainers
import reactor.core.publisher.Flux

import scala.compiletime.uninitialized

// tag::clazz[]
@MicronautTest
@Property(name = "r2dbc.datasources.default.db-type", value = "mysql")
@Sql(value = Array("classpath:create.sql", "classpath:datasource_1_insert.sql"), resourceType = classOf[ConnectionFactory])
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Testcontainers(disabledWithoutDocker = true)
class MySqlConnectionTest extends TestPropertyProvider:

  override def getProperties: java.util.Map[String, String] = MySQL.properties

  @Inject
  private var connectionFactory: ConnectionFactory = uninitialized

  @Test
  def testSqlHasBeenInjected(): Unit =
    val result = Flux.usingWhen[String, Connection](
      Flux.from(connectionFactory.create()),
      connection =>
        Flux.from(connection.createStatement("SELECT name from MyTable where id = 2").execute())
          .flatMap(_.map((row, _) => row.get(0, classOf[String]))),
      _.close()
    ).blockFirst()

    assertEquals("Albatross", result)
// end::clazz[]
