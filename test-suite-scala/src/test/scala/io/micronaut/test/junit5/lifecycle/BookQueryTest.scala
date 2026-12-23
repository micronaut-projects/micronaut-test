package io.micronaut.test.junit5.lifecycle

import io.micronaut.context.annotation.Property
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import io.micronaut.transaction.annotation.Transactional
import jakarta.inject.Inject
import jakarta.persistence.EntityManager
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.{BeforeAll, RepeatedTest, TestInstance}

import scala.compiletime.uninitialized

@Property(name = "datasources.default.url", value = "jdbc:h2:mem:BookQueryTest;LOCK_TIMEOUT=10000;DB_CLOSE_ON_EXIT=FALSE")
@Property(name = "datasources.default.username", value = "sa")
@Property(name = "jpa.default.entity-scan.packages", value = "io.micronaut.test.junit5.lifecycle")
@Property(name = "jpa.default.properties.hibernate.hbm2ddl.auto", value = "create-drop")
// tag::clazz[]
@MicronautTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class BookQueryTest:

  @Inject
  private var entityManager: EntityManager = uninitialized

  @BeforeAll
  @Transactional // <1>
  def insertBooks(): Unit =
    entityManager.persist(Book("The Stand"))
  // end::clazz[]

  @RepeatedTest(2)
  def testDataIsRolledBack(): Unit =
    entityManager.persist(Book("It"))
    assertEquals(2, entityManager.createQuery("from Book", classOf[Book]).getResultList.size)
