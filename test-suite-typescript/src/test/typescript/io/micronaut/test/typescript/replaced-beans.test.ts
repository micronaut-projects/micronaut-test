import { inject } from "micronaut/test";
import { afterEach, describe, expect, it, vi } from "vitest";
import { MathController } from "./MathController";
import { MathServiceImpl } from "./MathServiceImpl";

afterEach(() => {
    vi.restoreAllMocks(); // <3>
});

describe("the math controller", () => {
    it.each([
        [2, "4"],
        [3, "9"]
    ])("returns what the service computes for %i", (num, square) => {
        const compute = vi.spyOn(inject(MathServiceImpl), "compute")
            .mockImplementation(n => n * n); // <1>

        expect(inject(MathController).compute(num)).toBe(square); // <2>
        expect(compute).toHaveBeenCalledExactlyOnceWith(num);
    });

    it("calls the real service otherwise", () => {
        expect(inject(MathController).compute(2)).toBe("8");
    });
});
