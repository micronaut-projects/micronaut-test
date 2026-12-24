import { Requires } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Test } from "java:org.junit.jupiter.api";

@MicronautTest
@Requires({ property: "does.not.exist" })
export class RequiresTest {

    @Test
    notExecuted(): void {
        Assertions.fail("Should never be executed");
    }
}
