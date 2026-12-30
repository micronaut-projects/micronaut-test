package io.micronaut.test.junit5

import io.micronaut.test.annotation.MockBean
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.Inject
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.mockito.Mockito.{mock, verify, when}

import scala.compiletime.uninitialized

@MicronautTest
class MathMockServiceTest:

  @Inject
  private var mathService: MathService = uninitialized // <3>

  @ParameterizedTest
  @CsvSource(Array("2,4", "3,9"))
  def testComputeNumToSquare(num: Int, square: Int): Unit =
    when(mathService.compute(10))
      .thenAnswer(_ => num * num)

    val result = mathService.compute(10)

    assertEquals(square, result)
    verify(mathService).compute(10) // <4>

  @MockBean(classOf[MathServiceImpl]) // <1>
  def mathServiceMock(): MathService =
    mock(classOf[MathService]) // <2>
