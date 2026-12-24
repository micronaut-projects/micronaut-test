import { Property } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Test } from "java:org.junit.jupiter.api";

@MicronautTest
@Property({ name: "foo.bar", value: "stuff" })
export class PropertyValueTest {

    @Property({ name: "foo.bar" })
    private val!: string;

    @Test
    initialValue(): void {
        Assertions.assertEquals("stuff", this.val);
    }

    @Property({ name: "foo.bar", value: "changed" })
    @Test
    valueChanged(): void {
        Assertions.assertEquals("changed", this.val);
    }
}
