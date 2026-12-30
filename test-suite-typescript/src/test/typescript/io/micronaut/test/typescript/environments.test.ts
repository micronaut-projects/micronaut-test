import { Environment } from "java:io.micronaut.context.env";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { inject } from "micronaut/test";
import { expect, it } from "vitest";

@MicronautTest({ environments: ["foo", "bar"] }) // <1>
class EnvironmentsConfiguration {
}

it("runs with the environments", () => {
    const active = inject(Environment).getActiveNames();

    expect(active.contains("foo")).toBe(true);
    expect(active.contains("bar")).toBe(true);
});
