package io.micronaut.test.junit5

import io.micronaut.context.annotation.{Property, Requires}
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.{Inject, Singleton}
import org.junit.jupiter.api.Assertions.assertInstanceOf
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation
import org.junit.jupiter.api.{Order, Test, TestMethodOrder}

import scala.compiletime.uninitialized

@MicronautTest(rebuildContext = true)
@Property(name = "foo.bar", value = "stuff")
@TestMethodOrder(classOf[OrderAnnotation])
class PropertyValueRequiresTest:

  @Inject
  private var myService: MyService = uninitialized

  @Test
  @Order(1)
  def testInitialValue(): Unit =
    assertInstanceOf(classOf[MyServiceStuff], myService)

  @Property(name = "foo.bar", value = "changed")
  @Test
  @Order(2)
  def testValueChanged(): Unit =
    assertInstanceOf(classOf[MyServiceChanged], myService)

  @Test
  @Order(3)
  def testValueRestored(): Unit =
    assertInstanceOf(classOf[MyServiceStuff], myService)

trait MyService

@Singleton
@Requires(property = "foo.bar", value = "stuff")
class MyServiceStuff extends MyService

@Singleton
@Requires(property = "foo.bar", value = "changed")
class MyServiceChanged extends MyService
