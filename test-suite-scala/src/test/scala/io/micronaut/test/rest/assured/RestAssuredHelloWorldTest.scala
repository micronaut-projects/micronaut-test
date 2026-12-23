package io.micronaut.test.rest.assured

import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import io.restassured.specification.RequestSpecification
import org.hamcrest.CoreMatchers.is
import org.junit.jupiter.api.Test

@MicronautTest
class RestAssuredHelloWorldTest:

  @Test
  def testHelloWorld(spec: RequestSpecification): Unit =
    spec
      .when().get("/hello/world")
      .`then`().statusCode(200)
        .body(is("Hello World"))
