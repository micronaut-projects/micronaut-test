import { Property } from "java:io.micronaut.context.annotation";
import { TaskExecutors } from "java:io.micronaut.scheduling";
import { ExecuteOn } from "java:io.micronaut.scheduling.annotation";
import { Sql } from "java:io.micronaut.test.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions, RepeatedTest } from "java:org.junit.jupiter.api";
import { Names } from "./Names";

@MicronautTest
@Property({ name: "datasources.default.url", value: "jdbc:h2:mem:SqlPhasesTest;LOCK_TIMEOUT=10000;DB_CLOSE_ON_EXIT=FALSE" })
@Sql("classpath:create.sql")
@Sql({ value: ["classpath:datasource_1_insert.sql"], phase: Sql.Phase.BEFORE_EACH }) // <1>
@Sql({ value: ["classpath:datasource_1_delete.sql"], phase: Sql.Phase.AFTER_EACH }) // <2>
@ExecuteOn(TaskExecutors.BLOCKING)
export class SqlPhasesTest {

    @Inject
    private names!: Names;

    @RepeatedTest(2)
    dataIsInsertedForEachTest(): void {
        Assertions.assertEquals("Aardvark,Albatross", this.names.all().join());
    }
}
