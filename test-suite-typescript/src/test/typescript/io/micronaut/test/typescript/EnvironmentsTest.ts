import { Environment } from "java:io.micronaut.context.env";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions, Test } from "java:org.junit.jupiter.api";

@MicronautTest({ environments: ["foo", "bar"] })
export class EnvironmentsTest {

    @Inject
    private environment!: Environment;

    @Test
    theEnvironmentsAreActive(): void {
        const active = this.environment.getActiveNames();
        Assertions.assertTrue(active.contains("foo"));
        Assertions.assertTrue(active.contains("bar"));
    }
}
