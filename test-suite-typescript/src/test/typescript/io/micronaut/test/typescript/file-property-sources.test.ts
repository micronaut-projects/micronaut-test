import { ApplicationContext } from "java:io.micronaut.context";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { String as JavaString } from "java:java.lang";
import { inject } from "micronaut/test";
import { expect, it } from "vitest";

@MicronautTest({ propertySources: "file:src/test/resources/io/micronaut/test/typescript/fileprops.properties" })
class FilePropertySourcesConfiguration {
}

it("has the properties of the file", () => {
    const context = inject(ApplicationContext);

    expect(context.getRequiredProperty("foo.file", JavaString)).toBe("file");
});
