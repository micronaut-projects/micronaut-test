package io.micronaut.test.junit5

import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.Inject
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

import scala.compiletime.uninitialized

@MicronautTest // <1>
class MathServiceTest:

  @Inject
  private var mathService: MathService = uninitialized // <2>

  @ParameterizedTest
  @CsvSource(Array("2,8", "3,12"))
  def testComputeNumToSquare(num: Int, square: Int): Unit =
    val result = mathService.compute(num) // <3>

    assertEquals(square, result)
