import { Property } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { MathServiceImpl } from "./MathServiceImpl";

@MicronautTest // <1>
@Property({ name: "foo.bar", value: "stuff" })
export class PropertyValueTest { // <2>

    @Property({ name: "foo.bar" })
    private val!: string;

    @Test
    initialValue(): void {
        Assertions.assertEquals("stuff", this.val);
    }

    @Test
    @Property({ name: "foo.bar", value: "changed" }) // <3>
    valueChanged(): void {
        Assertions.assertEquals("changed", this.val);
    }

    @Test
    parametersAreInjected(mathService: MathServiceImpl, @Property({ name: "foo.bar" }) val: string): void { // <4>
        Assertions.assertEquals(8, mathService.compute(2));
        Assertions.assertEquals("stuff", val);
    }
}
