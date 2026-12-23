package io.micronaut.test.junit5.lifecycle

import io.micronaut.context.annotation.Property
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.{Nested, Tag, Test}

// Rejected by Micronaut Test, so NestedConfigurationTest runs it through its own JUnit Platform launcher
@Tag("rejected")
// tag::clazz[]
@MicronautTest
class OuterTest:

  @Nested
  @Property(name = "some.key", value = "value") // <1>
  class Inner:
    // end::clazz[]

    @Test
    def neverRuns(): Unit = ()
