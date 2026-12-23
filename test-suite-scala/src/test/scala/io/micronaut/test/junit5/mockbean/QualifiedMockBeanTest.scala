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

  // tag::mock[]
  @MockBean(classOf[PlainHandler])
  @Handler("plain") // <1>
  def plainHandler(): PlainHandler =
    new PlainHandler:
      override def handle(): String = "mock"
  // end::mock[]

@Qualifier
class Handler(value: String) extends StaticAnnotation

@Singleton
@Handler("plain")
@Requires(property = "spec.name", value = "QualifiedMockBeanTest")
class PlainHandler:
  def handle(): String = "real"

@Singleton
@Requires(property = "spec.name", value = "QualifiedMockBeanTest")
class PlainConsumer(@Handler("plain") handler: PlainHandler):
  def handle(): String = handler.handle()
