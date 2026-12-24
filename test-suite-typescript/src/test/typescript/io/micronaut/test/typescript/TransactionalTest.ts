import { Property } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { TransactionOperations } from "java:io.micronaut.transaction";
import { Inject } from "java:jakarta.inject";
import { Connection } from "java:java.sql";
import { AfterEach, Assertions, BeforeEach, Test } from "java:org.junit.jupiter.api";

@MicronautTest({ transactional: true }) // <1>
@Property({ name: "datasources.default.url", value: "jdbc:h2:mem:TransactionalTest;LOCK_TIMEOUT=10000;DB_CLOSE_ON_EXIT=FALSE" })
export class TransactionalTest {

    @Inject
    private transactionOperations!: TransactionOperations<Connection>;

    @BeforeEach
    async setup(): Promise<void> {
        Assertions.assertTrue((await this.transactionOperations.findTransactionStatus()).isPresent()); // <2>
    }

    @AfterEach
    async cleanup(): Promise<void> {
        Assertions.assertTrue((await this.transactionOperations.findTransactionStatus()).isPresent()); // <3>
    }

    @Test
    async runsInsideATransaction(): Promise<void> {
        Assertions.assertTrue((await this.transactionOperations.findTransactionStatus()).isPresent()); // <4>
    }

    @Test
    async theTransactionLastsAcrossAnAwait(): Promise<void> {
        await new Promise<void>(resolve => setTimeout(resolve, 10));
        Assertions.assertTrue((await this.transactionOperations.findTransactionStatus()).isPresent()); // <5>
    }
}
