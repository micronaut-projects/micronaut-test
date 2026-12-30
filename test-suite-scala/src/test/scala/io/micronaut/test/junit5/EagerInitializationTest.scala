package io.micronaut.test.junit5

import io.micronaut.context.DefaultApplicationContextBuilder
import io.micronaut.context.annotation.{Property, Requires}
import io.micronaut.core.annotation.Introspected
import io.micronaut.http.annotation.{Controller, Get}
import io.micronaut.http.client.HttpClient
import io.micronaut.runtime.server.EmbeddedServer
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.Inject
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import scala.compiletime.uninitialized

@MicronautTest(contextBuilder = Array(classOf[EagerContextBuilder]))
@Property(name = "spec.name", value = "EagerInitializationTest")
class EagerInitializationTest:

  // tag::eager[]
  @Inject
  private var server: EmbeddedServer = uninitialized // <1>

  lazy val client: HttpClient =
    server.getApplicationContext.createBean(classOf[HttpClient], server.getURL) // <2>

  @Test
  def testEagerSingleton(): Unit =
    assertEquals("eager", client.toBlocking.retrieve("/eager")) // <3>
  // end::eager[]

@Requires(property = "spec.name", value = "EagerInitializationTest")
@Controller("/eager")
class EagerController:
  @Get
  def test(): String = "eager"

@Introspected
class EagerContextBuilder extends DefaultApplicationContextBuilder:
  eagerInitSingletons(true)
