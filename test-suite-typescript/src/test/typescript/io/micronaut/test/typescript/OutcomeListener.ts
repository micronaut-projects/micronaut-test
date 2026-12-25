import { Requires } from "java:io.micronaut.context.annotation";
import { OneObject } from "java:io.micronaut.context.typescript";
import { TestContext, TestExecutionListener } from "java:io.micronaut.test.context";
import { Singleton } from "java:jakarta.inject";

@Requires({ property: "spec.name", value: "TestOutcomeListenerTest" })
@Singleton
@OneObject // <1>
export class OutcomeListener implements TestExecutionListener.Required {

    private readonly outcomes: string[] = [];

    testSuccessful(testContext: TestContext): void {
        this.outcomes.push(`${testContext.getTestName()} successful`);
    }

    testFailed(testContext: TestContext): void { // <2>
        this.outcomes.push(`${testContext.getTestName()} failed: ${testContext.getTestException()?.getMessage()}`);
    }

    testAborted(testContext: TestContext): void { // <3>
        this.outcomes.push(`${testContext.getTestName()} aborted`);
    }

    testDisabled(testContext: TestContext, reason: string | null): void { // <4>
        this.outcomes.push(`${testContext.getTestName()} disabled: ${reason}`);
    }

    contains(outcome: string): boolean {
        return this.outcomes.includes(outcome);
    }
}
