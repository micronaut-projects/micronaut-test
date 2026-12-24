import { Property } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { TransactionOperations } from "java:io.micronaut.transaction";
import { Inject } from "java:jakarta.inject";
import { Connection } from "java:java.sql";
import { Assertions, Test } from "java:org.junit.jupiter.api";

@MicronautTest({ transactional: false }) // <1>
@Property({ name: "datasources.default.url", value: "jdbc:h2:mem:NonTransactionalTest;LOCK_TIMEOUT=10000;DB_CLOSE_ON_EXIT=FALSE" })
export class NonTransactionalTest {

    @Inject
    private transactionOperations!: TransactionOperations<Connection>;

    @Test
    async runsWithoutATransaction(): Promise<void> {
        Assertions.assertTrue((await this.transactionOperations.findTransactionStatus()).isEmpty()); // <2>
    }
}
