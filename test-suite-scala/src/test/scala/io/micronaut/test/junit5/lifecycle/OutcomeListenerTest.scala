package io.micronaut.test.junit5.lifecycle

import io.micronaut.context.annotation.Property
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Assertions.{assertEquals, fail}
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation
import org.junit.jupiter.api.{Disabled, Order, Test, TestMethodOrder}

@MicronautTest
@Property(name = "spec.name", value = "OutcomeListenerTest")
@TestMethodOrder(classOf[OrderAnnotation])
class OutcomeListenerTest(listener: OutcomeListener):

  @Test
  @Order(1)
  def first(): Unit = ()

  @Test
  @Order(2)
  @Disabled("never runs")
  def second(): Unit = fail("Should never be executed")

  @Test
  @Order(3)
  def outcomesAreReported(): Unit =
    assertEquals(List("first() succeeded", "second() disabled: never runs"), listener.outcomes.toList)
