package io.micronaut.test.junit5

import io.micronaut.context.annotation.Requires
import io.micronaut.context.env.Environment
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

// tag::clazz[]
@MicronautTest
@Requires(env = Array("my-env"))
class RequiresTest:

  @Test
  def runsOnlyInMyEnv(environment: Environment): Unit =
    assertTrue(environment.getActiveNames.contains("my-env"))
// end::clazz[]
