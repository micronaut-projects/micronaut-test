import { ApplicationContext } from "java:io.micronaut.context";
import { describe, expect, it, onTestFinished } from "vitest";
import { MyService } from "./ConditionalServices";

function run(properties: Record<string, string>): ApplicationContext {
    const context = ApplicationContext.run(properties); // <1>
    onTestFinished(() => context.close()); // <2>
    return context;
}

describe("the service that foo.bar selects", () => {
    it.each(["stuff", "changed"])("is the one for %s", value => {
        const context = run({ "foo.bar": value });

        expect(context.getBean(MyService).describe()).toBe(value); // <3>
    });

    it("is missing without the property", () => {
        expect(run({}).containsBean(MyService)).toBe(false);
    });
});
