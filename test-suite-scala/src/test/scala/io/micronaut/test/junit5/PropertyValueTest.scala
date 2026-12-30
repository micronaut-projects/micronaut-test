package io.micronaut.test.junit5

import io.micronaut.context.annotation.Property
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation
import org.junit.jupiter.api.{Order, Test, TestMethodOrder}

import scala.compiletime.uninitialized

@MicronautTest
@Property(name = "foo.bar", value = "stuff")
@TestMethodOrder(classOf[OrderAnnotation])
class PropertyValueTest:

  @Property(name = "foo.bar")
  private var value: String = uninitialized

  @Test
  @Order(1)
  def testInitialValue(): Unit =
    assertEquals("stuff", value)

  @Property(name = "foo.bar", value = "changed")
  @Test
  @Order(2)
  def testValueChanged(): Unit =
    assertEquals("changed", value)

  @Test
  @Order(3)
  def testValueRestored(): Unit =
    assertEquals("stuff", value)
