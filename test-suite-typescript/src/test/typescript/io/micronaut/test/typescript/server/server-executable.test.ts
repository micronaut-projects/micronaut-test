import { Property } from "java:io.micronaut.context.annotation";
import { EmbeddedServer } from "java:io.micronaut.runtime.server";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { TestExecutableEmbeddedServer } from "java:io.micronaut.test.support.server";
import { inject } from "micronaut/test";
import { expect, it } from "vitest";
import { TestClient } from "./TestClient";

// tag::executable[]
@MicronautTest
@Property({
    name: "micronaut.test.server.executable",
    value: "../test-junit5/src/test/apps/test-app.jar"
})
// end::executable[]
@Property({ name: "test.property", value: "good" })
// tag::executable[]
class ServerExecutableConfiguration {
}
// end::executable[]

it("calls the server of the process", async () => {
    const server = inject(EmbeddedServer);

    expect(server instanceof TestExecutableEmbeddedServer).toBe(true);
    expect(server.isRunning()).toBe(true);
    expect(await inject(TestClient).test()).toBe("Result = good");
});
