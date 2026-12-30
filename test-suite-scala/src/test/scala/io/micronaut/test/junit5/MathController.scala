package io.micronaut.test.junit5

import io.micronaut.http.MediaType
import io.micronaut.http.annotation.{Controller, Get}

@Controller("/math")
class MathController(mathService: MathService):

  @Get(uri = "/compute/{number}", processes = Array(MediaType.TEXT_PLAIN))
  def compute(number: Int): String =
    mathService.compute(number).toString
