import { ApplicationContext } from "java:io.micronaut.context";
import { Property } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { String as JavaString } from "java:java.lang";
import { inject } from "micronaut/test";
import { expect, it } from "vitest";

@MicronautTest
@Property({ name: "foo.bar", value: "stuff" }) // <1>
class PropertiesConfiguration {
}

it("has the property", () => {
    const context = inject(ApplicationContext);

    expect(context.getRequiredProperty("foo.bar", JavaString)).toBe("stuff");
});
