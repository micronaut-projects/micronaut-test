import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { PostConstruct, PreDestroy } from "java:jakarta.annotation";
import { Assertions, MethodOrderer, Order, Test, TestMethodOrder } from "java:org.junit.jupiter.api";

// Verifies the "Test instance lifecycle" section of the TypeScript chapter: @PostConstruct and @PreDestroy are
// called once for each test method.
@MicronautTest
@TestMethodOrder(MethodOrderer.OrderAnnotation)
export class PreDestroyTest {

    private static readonly events: string[] = [];

    @PostConstruct
    open(): void {
        PreDestroyTest.events.push("open");
    }

    @PreDestroy
    close(): void {
        PreDestroyTest.events.push("close");
    }

    @Test
    @Order(1)
    firstInstance(): void {
        Assertions.assertEquals("open", PreDestroyTest.events.join());
    }

    @Test
    @Order(2)
    secondInstance(): void {
        Assertions.assertEquals("open,close,open", PreDestroyTest.events.join());
    }
}
