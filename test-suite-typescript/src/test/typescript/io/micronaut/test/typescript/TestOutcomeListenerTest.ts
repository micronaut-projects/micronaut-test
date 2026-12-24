import { Property } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions, Disabled, MethodOrderer, Order, Test, TestMethodOrder } from "java:org.junit.jupiter.api";
import { OutcomeListener } from "./OutcomeListener";

@MicronautTest
@Property({ name: "spec.name", value: "TestOutcomeListenerTest" })
@TestMethodOrder(MethodOrderer.OrderAnnotation)
export class TestOutcomeListenerTest {

    @Inject
    private listener!: OutcomeListener;

    @Test
    @Order(1)
    first(): void {
        Assertions.assertFalse(this.listener.contains("first() successful"));
    }

    @Test
    @Order(2)
    @Disabled("never runs")
    second(): void {
        Assertions.fail("Should never be executed");
    }

    @Test
    @Order(3)
    theOutcomesAreReported(): void {
        Assertions.assertTrue(this.listener.contains("first() successful"));
        Assertions.assertTrue(this.listener.contains("second() disabled: never runs"));
    }
}
