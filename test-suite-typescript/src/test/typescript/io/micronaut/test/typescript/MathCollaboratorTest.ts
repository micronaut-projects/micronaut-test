import { Property, Replaces, Requires } from "java:io.micronaut.context.annotation";
import { OneObject } from "java:io.micronaut.context.typescript";
import { HttpClient } from "java:io.micronaut.http.client";
import { Client } from "java:io.micronaut.http.client.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject, Singleton } from "java:jakarta.inject";
import { Assertions } from "java:org.junit.jupiter.api";
import { ParameterizedTest } from "java:org.junit.jupiter.params";
import { CsvSource } from "java:org.junit.jupiter.params.provider";
import type { int } from "micronaut";
import type { MathService } from "./MathService";
import { MathServiceImpl } from "./MathServiceImpl";

@Singleton
@OneObject // <1>
@Replaces(MathServiceImpl) // <2>
@Requires({ property: "spec.name", value: "MathCollaboratorTest" }) // <3>
export class RecordingMathService implements MathService {

    private last: int | null = null;

    compute(num: int): int {
        this.last = num;
        return num * num;
    }

    lastNumber(): int | null {
        return this.last;
    }
}

@MicronautTest
@Property({ name: "spec.name", value: "MathCollaboratorTest" })
export class MathCollaboratorTest {

    @Inject
    private mathService!: RecordingMathService;

    @Inject
    @Client("/")
    private client!: HttpClient; // <4>

    @ParameterizedTest
    @CsvSource(["2,4", "3,9"])
    async theControllerComputesTheSquareOfTheNumber(num: int, square: string): Promise<void> {
        const result = await this.client.retrieve(`/math/compute/${num}`); // <5>

        Assertions.assertEquals(square, result);
        Assertions.assertEquals(num, this.mathService.lastNumber()); // <6>
    }
}
