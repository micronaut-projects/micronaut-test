import { Property } from "java:io.micronaut.context.annotation";
import { Sql } from "java:io.micronaut.test.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { inject } from "micronaut/test";
import { beforeEach, describe, expect, it } from "vitest";
import { Names } from "./Names";

@MicronautTest({ transactional: true }) // <1>
@Property({ name: "datasources.default.url", value: "jdbc:h2:mem:transactional;LOCK_TIMEOUT=10000;DB_CLOSE_ON_EXIT=FALSE" })
@Sql("classpath:create.sql")
class TransactionalConfiguration {
}

beforeEach(() => {
    inject(Names).add(1, "Aardvark"); // <2>
});

describe("a transactional test", () => {
    it.each(["Albatross", "Alligator"])("sees only its own %s", async name => {
        const names = inject(Names);

        names.add(2, name);
        await new Promise<void>(resolve => setTimeout(resolve, 10)); // <3>

        expect(names.all()).toEqual(["Aardvark", name]); // <4>
    });
});
