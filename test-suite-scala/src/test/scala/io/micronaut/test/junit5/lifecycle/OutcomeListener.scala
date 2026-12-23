package io.micronaut.test.junit5.lifecycle

import io.micronaut.context.annotation.Requires
import io.micronaut.test.context.{TestContext, TestExecutionListener}
import jakarta.inject.Singleton

import scala.collection.mutable.ListBuffer

@Requires(property = "spec.name", value = "OutcomeListenerTest")
// tag::clazz[]
@Singleton
class OutcomeListener extends TestExecutionListener:

  val outcomes: ListBuffer[String] = ListBuffer.empty

  override def testSuccessful(testContext: TestContext): Unit =
    outcomes += s"${testContext.getTestName} succeeded"

  override def testFailed(testContext: TestContext): Unit = // <1>
    outcomes += s"${testContext.getTestName} failed: ${testContext.getTestException}"

  override def testAborted(testContext: TestContext): Unit = // <2>
    outcomes += s"${testContext.getTestName} aborted"

  override def testDisabled(testContext: TestContext, reason: String): Unit = // <3>
    outcomes += s"${testContext.getTestName} disabled: $reason"
// end::clazz[]
