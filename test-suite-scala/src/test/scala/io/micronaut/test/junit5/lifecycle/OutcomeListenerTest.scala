package io.micronaut.test.junit5.lifecycle

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.platform.engine.discovery.DiscoverySelectors
import org.junit.platform.testkit.engine.EngineTestKit

class OutcomeListenerTest:

  @Test
  def outcomesAreReported(): Unit =
    EngineTestKit.engine("junit-jupiter")
      .enableImplicitConfigurationParameters(false)
      .selectors(DiscoverySelectors.selectClass(classOf[OutcomeFixture]))
      .execute()
      .testEvents
      .assertStatistics(_.succeeded(1).failed(1).aborted(1).skipped(1))

    assertEquals(
      Set(
        "passes() succeeded",
        "fails() failed: org.opentest4j.AssertionFailedError: on purpose",
        "aborts() aborted",
        "isDisabled() disabled: never runs"
      ),
      OutcomeFixture.listener.outcomes.toSet
    )
