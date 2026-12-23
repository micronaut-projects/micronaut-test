package io.micronaut.test.junit5

import io.micronaut.context.annotation.{Property, Requires}
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.Singleton
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.{Disabled, Test}
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.{Arguments, MethodSource}

import java.util.stream.Stream

@Property(name = "spec.name", value = "DisableResolveParametersTest")
@MicronautTest(resolveParameters = false)
class DisableResolveParametersTest:

  @ParameterizedTest
  @MethodSource(Array("fooArgs"))
  def foo(arg: Foo): Unit = // <1>
    assertNotNull(arg)

  @Test
  @Disabled("Doesn't work with resolverParameters set to false") // <2>
  def bar(arg: Foo): Unit =
    assertNotNull(arg)

object DisableResolveParametersTest:
  def fooArgs(): Stream[Arguments] = Stream.of(Arguments.of(Foo()))

@Requires(property = "spec.name", value = "DisableResolveParametersTest")
@Singleton
class Foo
