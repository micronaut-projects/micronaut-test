package io.micronaut.test.junit5.lifecycle

import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.annotation.{PostConstruct, PreDestroy}
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

import java.nio.file.{Files, Path}
import scala.compiletime.uninitialized

// tag::clazz[]
@MicronautTest
class ResourceTest:

  private var workspace: Path = uninitialized

  @PostConstruct
  def open(): Unit =
    workspace = Files.createTempDirectory("test")

  @PreDestroy
  def close(): Unit =
    Files.deleteIfExists(workspace)
  // end::clazz[]

  @Test
  def workspaceIsAvailable(): Unit =
    assertTrue(Files.isDirectory(workspace))
