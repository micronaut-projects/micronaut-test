package io.micronaut.test.junit5

import io.micronaut.context.annotation.Property
import io.micronaut.test.annotation.{Sql, TransactionMode}
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import javax.sql.DataSource
import scala.util.Using

// tag::clazz[]
@MicronautTest(transactionMode = TransactionMode.SINGLE_TRANSACTION)
@Property(name = "datasources.default.dialect", value = "H2")
@Property(name = "datasources.default.driverClassName", value = "org.h2.Driver")
@Property(name = "datasources.default.schema-generate", value = "CREATE_DROP")
@Property(name = "datasources.default.url", value = "jdbc:h2:mem:SqlDatasourceTest;LOCK_TIMEOUT=10000;DB_CLOSE_ON_EXIT=FALSE")
@Property(name = "datasources.default.username", value = "sa")
@Sql(Array("classpath:create.sql", "classpath:datasource_1_insert.sql")) // <1>
class SqlDatasourceTest(dataSource: DataSource):

  @Test
  def dataIsInserted(): Unit =
    assertEquals(List("Aardvark", "Albatross"), readAllNames(dataSource))

  def readAllNames(dataSource: DataSource): List[String] =
    Using.Manager { use =>
      val connection = use(dataSource.getConnection)
      val statement = use(connection.prepareStatement("select name from MyTable order by id"))
      val resultSet = use(statement.executeQuery())
      Iterator.continually(resultSet).takeWhile(_.next()).map(_.getString(1)).toList
    }.get
// end::clazz[]
