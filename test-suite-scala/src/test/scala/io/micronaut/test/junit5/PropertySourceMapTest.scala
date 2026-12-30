package io.micronaut.test.junit5

import io.micronaut.context.annotation.Property
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import io.micronaut.test.support.TestPropertyProvider
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.{Test, TestInstance}

import scala.compiletime.uninitialized
import scala.jdk.CollectionConverters.*

@MicronautTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class PropertySourceMapTest extends TestPropertyProvider:

  @Property(name = "foo.bar")
  private var value: String = uninitialized

  @Test
  def testPropertySource(): Unit =
    assertEquals("one", value)

  override def getProperties: java.util.Map[String, String] =
    Map(
      "foo.bar" -> "one",
      "foo.baz" -> "two"
    ).asJava
