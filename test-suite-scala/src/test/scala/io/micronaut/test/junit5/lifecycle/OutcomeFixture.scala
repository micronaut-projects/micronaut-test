package io.micronaut.test.junit5.lifecycle

import io.micronaut.context.annotation.Property
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Assertions.fail
import org.junit.jupiter.api.Assumptions.assumeTrue
import org.junit.jupiter.api.{Disabled, Tag, Test}

import scala.compiletime.uninitialized

/** Has a test for each outcome. OutcomeListenerTest runs it through its own JUnit Platform launcher. */
@Tag("fixture")
@MicronautTest
@Property(name = "spec.name", value = "OutcomeFixture")
class OutcomeFixture(listener: OutcomeListener):

  OutcomeFixture.listener = listener

  @Test
  def passes(): Unit = ()

  @Test
  def fails(): Unit = fail("on purpose")

  @Test
  def aborts(): Unit = assumeTrue(false)

  @Test
  @Disabled("never runs")
  def isDisabled(): Unit = ()

object OutcomeFixture:

  var listener: OutcomeListener = uninitialized
