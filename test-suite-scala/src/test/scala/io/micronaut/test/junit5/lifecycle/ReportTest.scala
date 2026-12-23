package io.micronaut.test.junit5.lifecycle

import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.Singleton
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.{BeforeAll, Test}

import scala.compiletime.uninitialized

// tag::clazz[]
@MicronautTest
class ReportTest:
  import ReportTest.report
  // end::clazz[]

  @Test
  def reportIsBuilt(): Unit =
    assertEquals(Report("sales"), report)

// tag::clazz[]

object ReportTest:
  var report: Report = uninitialized

  @BeforeAll
  def buildReport(reportService: ReportService): Unit = // <1>
    report = reportService.build()
// end::clazz[]

case class Report(name: String)

@Singleton
class ReportService:
  def build(): Report = Report("sales")
