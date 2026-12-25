import { ApplicationContext } from "java:io.micronaut.context";
import { inject } from "micronaut/test";
import { afterAll, afterEach, beforeAll, beforeEach, describe, expect, it } from "vitest";

const events: string[] = [];

beforeAll(() => { // <1>
    events.push("start");
});

beforeEach(() => { // <2>
    events.push("before");
});

afterEach(() => {
    events.push("after");
});

afterAll(() => {
    events.length = 0;
});

describe("the hooks", () => {
    it("run before the first test", () => {
        expect(events).toEqual(["start", "before"]);
    });

    it("run around each test", () => {
        expect(events).toEqual(["start", "before", "after", "before"]);
    });

    it.skip("do not run for a skipped test", () => { // <3>
        expect.unreachable();
    });
});

const hasFeature = inject(ApplicationContext).containsProperty("does.not.exist");

describe.runIf(hasFeature)("the feature", () => { // <4>
    it("is tested where it is configured", () => {
        expect.unreachable();
    });
});
