import { ApplicationContext } from "java:io.micronaut.context";
import { inject } from "micronaut/test";
import { afterEach, beforeAll, beforeEach, describe, expect, it } from "vitest";
import { MathServiceImpl } from "./MathServiceImpl";

let mathService: MathServiceImpl;
const results: number[] = [];

beforeAll(() => { // <1>
    mathService = inject(MathServiceImpl);
});

beforeEach(() => { // <2>
    results.push(mathService.compute(2));
});

afterEach(() => {
    results.length = 0;
});

describe("the results", () => {
    it("have what beforeEach computed", () => {
        expect(results).toEqual([8]);
    });

    it("start again for each test", () => {
        results.push(mathService.compute(3));

        expect(results).toEqual([8, 12]);
    });

    it.skip("are not computed for a skipped test", () => { // <3>
        expect.unreachable();
    });
});

const hasFeature = inject(ApplicationContext).containsProperty("does.not.exist");

describe.runIf(hasFeature)("the feature", () => { // <4>
    it("is tested where it is configured", () => {
        expect.unreachable();
    });
});
