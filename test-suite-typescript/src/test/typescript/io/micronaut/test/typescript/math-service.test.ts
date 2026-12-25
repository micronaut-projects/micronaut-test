import { inject } from "micronaut/test";
import { describe, expect, it } from "vitest";
import { MathServiceImpl } from "./MathServiceImpl";

describe("the math service", () => {
    it.each([
        [2, 8],
        [3, 12]
    ])("computes four times %i", (num, expected) => { // <1>
        const mathService = inject(MathServiceImpl); // <2>

        expect(mathService.compute(num)).toBe(expected); // <3>
    });
});
