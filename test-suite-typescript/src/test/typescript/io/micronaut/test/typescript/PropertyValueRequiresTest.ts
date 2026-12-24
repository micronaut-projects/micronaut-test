import { ApplicationContext } from "java:io.micronaut.context";
import { Property, Requires } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject, Singleton } from "java:jakarta.inject";
import { Assertions, Test } from "java:org.junit.jupiter.api";

export abstract class MyService {
    abstract describe(): string;
}

@Singleton
@Requires({ property: "foo.bar", value: "stuff" })
export class MyServiceStuff extends MyService {
    describe(): string {
        return "stuff";
    }
}

@Singleton
@Requires({ property: "foo.bar", value: "changed" })
export class MyServiceChanged extends MyService {
    describe(): string {
        return "changed";
    }
}

@MicronautTest
@Property({ name: "foo.bar", value: "stuff" })
export class PropertyValueRequiresTest {

    @Inject
    private myService!: MyService;

    @Test
    initialValue(): void {
        Assertions.assertEquals("stuff", this.myService.describe());
    }

    @Test
    valueChanged(): void {
        const context = ApplicationContext.run({ "foo.bar": "changed" }); // <1>
        try {
            Assertions.assertEquals("changed", context.getBean(MyService).describe()); // <2>
        } finally {
            context.close();
        }
    }
}
