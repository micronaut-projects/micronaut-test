package io.micronaut.test.junit5

import io.micronaut.context.annotation.Property
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

@MicronautTest(propertySources = Array("myprops.properties"))
class PropertySourceTest(@Property(name = "foo.bar") value: String):

  @Test
  def testPropertySource(): Unit =
    assertEquals("foo", value)

@MicronautTest(propertySources = Array("file:src/test/resources/io/micronaut/test/junit5/fileprops.properties"))
class FilePropertySourceTest(@Property(name = "foo.file") value: String):

  @Test
  def testFilePropertySource(): Unit =
    assertEquals("file", value)
