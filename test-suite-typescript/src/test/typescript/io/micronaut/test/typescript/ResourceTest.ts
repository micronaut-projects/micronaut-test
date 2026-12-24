import { TaskExecutors } from "java:io.micronaut.scheduling";
import { ExecuteOn } from "java:io.micronaut.scheduling.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { PostConstruct, PreDestroy } from "java:jakarta.annotation";
import { Files, Path } from "java:java.nio.file";
import { Assertions, Test } from "java:org.junit.jupiter.api";

@MicronautTest
@ExecuteOn(TaskExecutors.BLOCKING)
export class ResourceTest {

    private workspace!: Path;

    @PostConstruct
    open(): void {
        this.workspace = Files.createTempDirectory("test");
    }

    @PreDestroy
    close(): void {
        Files.delete(this.workspace);
    }

    @Test
    workspaceAvailable(): void {
        Assertions.assertTrue(Files.isDirectory(this.workspace));
    }
}
