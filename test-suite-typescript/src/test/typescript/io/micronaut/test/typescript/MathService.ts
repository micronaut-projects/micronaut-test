import type { int } from "micronaut";

export interface MathService {

    compute(num: int): int;
}
