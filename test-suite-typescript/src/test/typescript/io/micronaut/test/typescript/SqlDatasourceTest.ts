import { Property } from "java:io.micronaut.context.annotation";
import { TaskExecutors } from "java:io.micronaut.scheduling";
import { ExecuteOn } from "java:io.micronaut.scheduling.annotation";
import { Sql, TransactionMode } from "java:io.micronaut.test.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { DataSource } from "java:javax.sql";
import { Assertions, Test } from "java:org.junit.jupiter.api";

// tag::clazz[]
@MicronautTest({ transactionMode: TransactionMode.SINGLE_TRANSACTION })
@Property({ name: "datasources.default.dialect", value: "H2" })
@Property({ name: "datasources.default.driverClassName", value: "org.h2.Driver" })
@Property({ name: "datasources.default.schema-generate", value: "CREATE_DROP" })
@Property({ name: "datasources.default.url", value: "jdbc:h2:mem:SqlDatasourceTest;LOCK_TIMEOUT=10000;DB_CLOSE_ON_EXIT=FALSE" })
@Property({ name: "datasources.default.username", value: "sa" })
@Sql(["classpath:create.sql", "classpath:datasource_1_insert.sql"]) // <1>
@ExecuteOn(TaskExecutors.BLOCKING)
export class SqlDatasourceTest {

    @Inject
    private dataSource!: DataSource;

    @Test
    dataIsInserted(): void {
        Assertions.assertEquals("Aardvark,Albatross", this.readAllNames().join());
    }

    private readAllNames(): string[] {
        const names: string[] = [];
        const connection = this.dataSource.getConnection();
        try {
            const rows = connection.prepareStatement("select name from MyTable order by id").executeQuery();
            while (rows.next()) {
                names.push(rows.getString(1)!);
            }
        } finally {
            connection.close();
        }
        return names;
    }
}
// end::clazz[]
