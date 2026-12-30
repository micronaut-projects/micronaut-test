import { Property } from "java:io.micronaut.context.annotation";
import { Sql } from "java:io.micronaut.test.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { inject } from "micronaut/test";
import { expect, it } from "vitest";
import { Names } from "./Names";

// tag::clazz[]
@MicronautTest
@Property({ name: "datasources.default.dialect", value: "H2" })
@Property({ name: "datasources.default.driverClassName", value: "org.h2.Driver" })
@Property({ name: "datasources.default.schema-generate", value: "CREATE_DROP" })
@Property({ name: "datasources.default.url", value: "jdbc:h2:mem:sql-datasource;LOCK_TIMEOUT=10000;DB_CLOSE_ON_EXIT=FALSE" })
@Property({ name: "datasources.default.username", value: "sa" })
@Sql(["classpath:create.sql", "classpath:datasource_1_insert.sql"]) // <1>
class SqlDatasourceConfiguration {
}

it("has the inserted data", () => {
    expect(inject(Names).all()).toEqual(["Aardvark", "Albatross"]);
});
// end::clazz[]
