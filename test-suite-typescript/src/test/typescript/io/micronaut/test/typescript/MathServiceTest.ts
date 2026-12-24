import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions } from "java:org.junit.jupiter.api";
import { ParameterizedTest } from "java:org.junit.jupiter.params";
import { CsvSource } from "java:org.junit.jupiter.params.provider";
import type { int } from "micronaut";
import type { MathService } from "./MathService";

@MicronautTest // <1>
export class MathServiceTest {

    @Inject
    private mathService!: MathService; // <2>

    @ParameterizedTest
    @CsvSource(["2,8", "3,12"])
    computesFourTimesTheNumber(num: int, expected: int): void {
        const result = this.mathService.compute(num); // <3>

        Assertions.assertEquals(expected, result);
    }
}
