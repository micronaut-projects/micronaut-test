package io.micronaut.test.junit5

import io.micronaut.http.HttpRequest
import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.test.annotation.MockBean
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.Inject
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.mockito.Mockito.{mock, verify, when}

import scala.compiletime.uninitialized

@MicronautTest
class MathCollaboratorTest:

  @Inject
  private var mathService: MathService = uninitialized

  @Inject
  @Client("/")
  private var client: HttpClient = uninitialized // <2>

  @ParameterizedTest
  @CsvSource(Array("2,4", "3,9"))
  def testComputeNumToSquare(num: Int, square: Int): Unit =
    when(mathService.compute(num))
      .thenAnswer(_ => num * num)

    val result = client.toBlocking.retrieve(HttpRequest.GET[Any](s"/math/compute/$num"), classOf[Int]) // <3>

    assertEquals(square, result)
    verify(mathService).compute(num) // <4>

  @MockBean(classOf[MathServiceImpl]) // <1>
  def mathServiceMock(): MathService =
    mock(classOf[MathService])
