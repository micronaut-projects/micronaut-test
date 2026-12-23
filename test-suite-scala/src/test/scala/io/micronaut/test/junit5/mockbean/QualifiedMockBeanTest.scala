package io.micronaut.test.junit5.mockbean

import io.micronaut.context.ApplicationContext
import io.micronaut.context.annotation.{Property, Requires}
import io.micronaut.test.annotation.MockBean
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.{Qualifier, Singleton}
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import scala.annotation.StaticAnnotation

/**
 * A mock replacing a qualified bean declares the same qualifier, so qualified injection points find it.
 */
@MicronautTest
@Property(name = "spec.name", value = "QualifiedMockBeanTest")
class QualifiedMockBeanTest(applicationContext: ApplicationContext):

  @Test
  def qualifiedInjectionPointGetsTheMock(): Unit =
    assertEquals("mock", applicationContext.getBean(classOf[PlainConsumer]).handle())

  @Test
  def otherQualifierIsNotReplacedByTheMock(): Unit =
    assertEquals("other", applicationContext.getBean(classOf[OtherConsumer]).handle())

  // tag::mock[]
  @MockBean(classOf[PlainHandler])
  @Handler("plain") // <1>
  def plainHandler(): PlainHandler =
    new PlainHandler:
      override def handle(): String = "mock"
  // end::mock[]

@Qualifier
class Handler(value: String) extends StaticAnnotation

trait MessageHandler:
  def handle(): String

@Singleton
@Handler("plain")
@Requires(property = "spec.name", value = "QualifiedMockBeanTest")
class PlainHandler extends MessageHandler:
  override def handle(): String = "real"

@Singleton
@Handler("other")
@Requires(property = "spec.name", value = "QualifiedMockBeanTest")
class OtherHandler extends MessageHandler:
  override def handle(): String = "other"

@Singleton
@Requires(property = "spec.name", value = "QualifiedMockBeanTest")
class OtherConsumer(@Handler("other") handler: MessageHandler):
  def handle(): String = handler.handle()

@Singleton
@Requires(property = "spec.name", value = "QualifiedMockBeanTest")
class PlainConsumer(@Handler("plain") handler: MessageHandler):
  def handle(): String = handler.handle()
