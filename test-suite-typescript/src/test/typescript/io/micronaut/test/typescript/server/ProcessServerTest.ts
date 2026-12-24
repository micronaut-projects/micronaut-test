import { Property } from "java:io.micronaut.context.annotation";
import { HttpStatus } from "java:io.micronaut.http";
import { HttpClient } from "java:io.micronaut.http.client";
import { Client } from "java:io.micronaut.http.client.annotation";
import { EmbeddedServer } from "java:io.micronaut.runtime.server";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { TestExecutableEmbeddedServer } from "java:io.micronaut.test.support.server";
import { Inject } from "java:jakarta.inject";
import { String as JavaString } from "java:java.lang";
import { Assertions, Test } from "java:org.junit.jupiter.api";

@MicronautTest
// tag::executable[]
@Property({
    name: "micronaut.test.server.executable",
    value: "../test-junit5/src/test/apps/test-app.jar"
})
// end::executable[]
@Property({ name: "test.property", value: "good" })
export class ProcessServerTest {

    @Inject
    private embeddedServer!: EmbeddedServer;

    @Inject
    @Client("/")
    private client!: HttpClient;

    @Test
    async serverAvailable(): Promise<void> {
        const response = await this.client.exchange("/test", JavaString);

        Assertions.assertTrue(this.embeddedServer instanceof TestExecutableEmbeddedServer);
        Assertions.assertTrue(this.embeddedServer.isRunning());
        Assertions.assertEquals(HttpStatus.OK, response!.status());
        Assertions.assertEquals("Result = good", response!.body());
    }
}
