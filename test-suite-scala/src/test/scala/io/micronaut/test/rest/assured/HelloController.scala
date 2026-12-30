package io.micronaut.test.rest.assured

import io.micronaut.http.MediaType
import io.micronaut.http.annotation.{Controller, Get, Produces}

@Controller("/hello")
class HelloController:

  @Get("/world")
  @Produces(Array(MediaType.TEXT_PLAIN))
  def hello(): String = "Hello World"
