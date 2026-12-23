package io.micronaut.test.junit5

import io.micronaut.context.annotation.Requires
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Assertions.fail
import org.junit.jupiter.api.Test

// tag::clazz[]
@MicronautTest
@Requires(env = Array("my-env"))
class RequiresTest:
  // ...
  // end::clazz[]

  @Test
  def testNotExecuted(): Unit =
    fail("Should never be executed")
