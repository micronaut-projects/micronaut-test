package io.micronaut.test.junit5.lifecycle

import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.{Nested, Test}

// tag::clazz[]
@MicronautTest
class OrderServiceTest(orderService: OrderService): // <1>

  @Nested
  class Placing:

    @Test
    def placesAnOrder(): Unit =
      assertEquals("placed book", orderService.place("book"))

  @Nested
  class Cancelling:

    @Test
    def cancelsAnOrder(): Unit = // <2>
      assertEquals("cancelled book", orderService.cancel("book"))
// end::clazz[]
