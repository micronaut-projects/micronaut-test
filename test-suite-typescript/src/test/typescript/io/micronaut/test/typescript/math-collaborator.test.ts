import { Property } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { inject } from "micronaut/test";
import { expect, it } from "vitest";
import { MathClient } from "./MathClient";
import { RecordingMathService } from "./RecordingMathService";

@MicronautTest
@Property({ name: "spec.name", value: "math-collaborator" }) // <1>
class MathCollaboratorConfiguration {
}

it.each([
    [2, "4"],
    [3, "9"]
])("computes the square of %i over HTTP", async (num, square) => {
    const result = await inject(MathClient).compute(num); // <2>

    expect(result).toBe(square);
    expect(inject(RecordingMathService).lastNumber()).toBe(num); // <3>
});
