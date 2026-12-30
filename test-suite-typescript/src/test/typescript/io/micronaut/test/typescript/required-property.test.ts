import { Requires } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { expect, it } from "vitest";

@MicronautTest
@Requires({ property: "does.not.exist" })
class RequiredPropertyConfiguration {
}

it("does not run", () => {
    expect.unreachable("Should never be executed");
});
