package example.micronaut

import io.micronaut.test.annotation.Sql
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import io.micronaut.test.support.TestPropertyProvider
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation
import org.junit.jupiter.api.{Order, Test, TestInstance, TestMethodOrder}
import org.testcontainers.junit.jupiter.Testcontainers

@Sql(scripts = Array("classpath:twoproducts.sql"))
// tag::rollback[]
@Sql(scripts = Array("classpath:rollbacktwoproducts.sql"), phase = Sql.Phase.AFTER_EACH) // <1>
// end::rollback[]
@MicronautTest(startApplication = false)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(classOf[OrderAnnotation])
@Testcontainers(disabledWithoutDocker = true)
class TwoProductsThenNoneTest extends TestPropertyProvider:

  override def getProperties: java.util.Map[String, String] = PostgreSQL.properties

  @Test
  @Order(1)
  def thereAreTwoProducts(productRepository: ProductRepository): Unit =
    assertEquals(2L, productRepository.count())

  @Test
  @Order(2)
  def thereAreThenZeroProducts(productRepository: ProductRepository): Unit =
    assertEquals(0L, productRepository.count())
