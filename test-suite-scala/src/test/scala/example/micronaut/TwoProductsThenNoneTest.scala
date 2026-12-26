package example.micronaut

import io.micronaut.test.annotation.Sql
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import io.micronaut.test.support.TestPropertyProvider
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.{RepeatedTest, RepetitionInfo, TestInstance}
import org.testcontainers.junit.jupiter.Testcontainers

@Sql(scripts = Array("classpath:twoproducts.sql"))
// tag::rollback[]
@Sql(scripts = Array("classpath:rollbacktwoproducts.sql"), phase = Sql.Phase.AFTER_EACH) // <1>
// end::rollback[]
@MicronautTest(startApplication = false)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Testcontainers(disabledWithoutDocker = true)
class TwoProductsThenNoneTest extends TestPropertyProvider:

  override def getProperties: java.util.Map[String, String] = PostgreSQL.properties

  @RepeatedTest(2)
  def thereAreTwoProductsThenNone(repetition: RepetitionInfo, productRepository: ProductRepository): Unit =
    val expected = if repetition.getCurrentRepetition == 1 then 2L else 0L
    assertEquals(expected, productRepository.count())
