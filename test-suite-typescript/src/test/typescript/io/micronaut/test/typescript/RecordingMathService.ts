import { Replaces, Requires } from "java:io.micronaut.context.annotation";
import { OneObject } from "java:io.micronaut.context.typescript";
import { Singleton } from "java:jakarta.inject";
import type { int } from "micronaut";
import type { MathService } from "./MathService";
import { MathServiceImpl } from "./MathServiceImpl";

@Singleton
@OneObject // <1>
@Replaces(MathServiceImpl) // <2>
@Requires({ property: "spec.name", value: "math-collaborator" }) // <3>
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
