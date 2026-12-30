package io.micronaut.test.junit5.server

import io.micronaut.context.annotation.Property
import io.micronaut.http.HttpStatus
import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.runtime.server.EmbeddedServer
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import io.micronaut.test.support.TestPropertyProvider
import io.micronaut.test.support.server.TestExecutableEmbeddedServer
import jakarta.inject.Inject
import org.junit.jupiter.api.Assertions.{assertEquals, assertInstanceOf, assertTrue}
import org.junit.jupiter.api.{Test, TestInstance}

import scala.compiletime.uninitialized
import scala.jdk.CollectionConverters.*

@MicronautTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
// tag::executable[]
@Property(
  name = TestExecutableEmbeddedServer.PROPERTY,
  value = "../test-junit5/src/test/apps/test-app.jar"
)
// end::executable[]
class ProcessServerTest extends TestPropertyProvider:

  @Inject
  private var embeddedServer: EmbeddedServer = uninitialized

  @Inject
  @Client("/")
  private var client: HttpClient = uninitialized

  @Test
  def testServerAvailable(): Unit =
    val response = client.toBlocking.exchange("/test", classOf[String])

    assertInstanceOf(classOf[TestExecutableEmbeddedServer], embeddedServer)
    assertTrue(embeddedServer.isRunning)
    assertEquals(HttpStatus.OK, response.status)
    assertEquals("Result = good", response.body)

  override def getProperties: java.util.Map[String, String] =
    Map("test.property" -> "good").asJava
