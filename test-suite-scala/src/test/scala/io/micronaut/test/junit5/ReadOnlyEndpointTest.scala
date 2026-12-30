package io.micronaut.test.junit5

import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.parallel.{Execution, ExecutionMode}
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

// tag::clazz[]
@MicronautTest
@Execution(ExecutionMode.CONCURRENT) // <1>
class ReadOnlyEndpointTest(@Client("/") client: HttpClient):

  @ParameterizedTest
  @ValueSource(strings = Array("1", "2", "3"))
  def endpointResponds(number: String): Unit =
    assertEquals(number.toInt * 4, client.toBlocking.retrieve(s"/math/compute/$number").toInt)
// end::clazz[]
