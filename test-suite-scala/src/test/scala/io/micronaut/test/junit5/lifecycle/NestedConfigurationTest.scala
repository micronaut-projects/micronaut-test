package io.micronaut.test.junit5.lifecycle

import org.junit.jupiter.api.Assertions.{assertEquals, assertTrue}
import org.junit.jupiter.api.Test
import org.junit.platform.engine.TestExecutionResult
import org.junit.platform.engine.discovery.DiscoverySelectors
import org.junit.platform.testkit.engine.EngineTestKit

import scala.jdk.CollectionConverters.*
import scala.jdk.OptionConverters.*

class NestedConfigurationTest:

  @Test
  def nestedPropertyIsRejected(): Unit =
    val messages = EngineTestKit.engine("junit-jupiter")
      .enableImplicitConfigurationParameters(false)
      .selectors(DiscoverySelectors.selectClass(classOf[OuterTest]))
      .execute()
      .containerEvents.failed.list.asScala.toList
      .flatMap(_.getPayload(classOf[TestExecutionResult]).toScala)
      .flatMap(_.getThrowable.toScala)
      .map(_.getMessage)

    assertEquals(1, messages.size)
    assertTrue(messages.head.contains("@Property cannot be declared on the @Nested class"), messages.head)
