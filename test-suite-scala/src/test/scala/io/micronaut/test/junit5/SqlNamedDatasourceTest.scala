package io.micronaut.test.junit5

import io.micronaut.context.annotation.Property
import io.micronaut.test.annotation.Sql
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.Named
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import javax.sql.DataSource
import scala.util.Using

// tag::clazz[]
@MicronautTest
@Sql(dataSourceName = "one", value = Array("classpath:create.sql", "classpath:datasource_1_insert.sql")) // <1>
@Property(name = "datasources.one.dialect", value = "H2")
@Property(name = "datasources.one.driverClassName", value = "org.h2.Driver")
@Property(name = "datasources.one.schema-generate", value = "CREATE_DROP")
@Property(name = "datasources.one.url", value = "jdbc:h2:mem:databaseOne;LOCK_TIMEOUT=10000;DB_CLOSE_ON_EXIT=FALSE")
@Property(name = "datasources.one.username", value = "sa")

@Sql(dataSourceName = "two", scripts = Array("classpath:create.sql", "classpath:datasource_2_insert.sql")) // <1>
@Property(name = "datasources.two.dialect", value = "H2")
@Property(name = "datasources.two.driverClassName", value = "org.h2.Driver")
@Property(name = "datasources.two.schema-generate", value = "CREATE_DROP")
@Property(name = "datasources.two.url", value = "jdbc:h2:mem:databaseTwo;LOCK_TIMEOUT=10000;DB_CLOSE_ON_EXIT=FALSE")
@Property(name = "datasources.two.username", value = "sa")
class SqlNamedDatasourceTest(@Named("one") dataSource1: DataSource, @Named("two") dataSource2: DataSource):

  @Test
  def dataIsInserted(): Unit =
    assertEquals(List("Aardvark", "Albatross"), readAllNames(dataSource1))
    assertEquals(List("Bear", "Bumblebee"), readAllNames(dataSource2))

  def readAllNames(dataSource: DataSource): List[String] =
    Using.Manager { use =>
      val connection = use(dataSource.getConnection)
      val statement = use(connection.prepareStatement("select name from MyTable order by id"))
      val resultSet = use(statement.executeQuery())
      Iterator.continually(resultSet).takeWhile(_.next()).map(_.getString(1)).toList
    }.get
// end::clazz[]
