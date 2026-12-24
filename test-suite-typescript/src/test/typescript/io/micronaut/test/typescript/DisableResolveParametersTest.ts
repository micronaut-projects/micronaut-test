import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Disabled, Test } from "java:org.junit.jupiter.api";
import type { MathService } from "./MathService";

@MicronautTest({ resolveParameters: false })
export class DisableResolveParametersTest {

    @Test
    withoutParameters(): void { // <1>
    }

    @Test
    @Disabled("Doesn't work with resolveParameters set to false") // <2>
    withAParameter(mathService: MathService): void {
        Assertions.assertNotNull(mathService);
    }
}
