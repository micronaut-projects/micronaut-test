import { MockBean } from "java:io.micronaut.test.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions } from "java:org.junit.jupiter.api";
import { ParameterizedTest } from "java:org.junit.jupiter.params";
import { CsvSource } from "java:org.junit.jupiter.params.provider";
import type { int } from "micronaut";
import type { MathService } from "./MathService";
import { MathServiceImpl } from "./MathServiceImpl";

export class SquareMathService implements MathService { // <1>

    compute(num: int): int {
        return num * num;
    }
}

@MicronautTest
export class MathMockServiceTest {

    @Inject
    private mathService!: MathService; // <3>

    @ParameterizedTest
    @CsvSource(["2,4", "3,9"])
    computesTheSquareOfTheNumber(num: int, square: int): void {
        Assertions.assertEquals(square, this.mathService.compute(num));
    }

    @MockBean(MathServiceImpl) // <2>
    squares(): MathService {
        return new SquareMathService();
    }
}
