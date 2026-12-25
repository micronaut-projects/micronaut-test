import { Property } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { TransactionOperations } from "java:io.micronaut.transaction";
import { inject } from "micronaut/test";
import { expect, it } from "vitest";

@MicronautTest({ transactional: false }) // <1>
@Property({ name: "datasources.default.url", value: "jdbc:h2:mem:non-transactional;LOCK_TIMEOUT=10000;DB_CLOSE_ON_EXIT=FALSE" })
class NonTransactionalConfiguration {
}

it("runs without a transaction", async () => {
    const status = await inject(TransactionOperations).findTransactionStatus();

    expect(status.isEmpty()).toBe(true); // <2>
});
