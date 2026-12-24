import { Property } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Test } from "java:org.junit.jupiter.api";

@MicronautTest({ propertySources: "myprops.properties" })
export class PropertySourceTest {

    @Property({ name: "foo.bar" })
    private val!: string;

    @Test
    propertySource(): void {
        Assertions.assertEquals("foo", this.val);
    }
}

@MicronautTest({ propertySources: "file:src/test/resources/io/micronaut/test/typescript/fileprops.properties" })
export class FilePropertySourceTest {

    @Property({ name: "foo.file" })
    private val!: string;

    @Test
    filePropertySource(): void {
        Assertions.assertEquals("file", this.val);
    }
}
