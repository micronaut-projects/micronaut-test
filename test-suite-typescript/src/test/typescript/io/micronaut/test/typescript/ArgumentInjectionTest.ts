import { Property, Value } from "java:io.micronaut.context.annotation";
import { HttpClient } from "java:io.micronaut.http.client";
import { Client } from "java:io.micronaut.http.client.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import type { MathService } from "./MathService";

@MicronautTest
@Property({ name: "foo.bar", value: "test" })
export class ArgumentInjectionTest {

    @Test
    async argumentsAreInjected(
        mathService: MathService,
        @Property({ name: "foo.bar" }) val: string,
        @Client("/") client: HttpClient
    ): Promise<void> {
        Assertions.assertEquals(8, mathService.compute(2));
        Assertions.assertEquals("test", val);
        Assertions.assertEquals("8", await client.retrieve("/math/compute/2"));
    }

    @Test
    valueIsInjected(@Value("${foo.bar}") val: string): void {
        Assertions.assertEquals("test", val);
    }
}
