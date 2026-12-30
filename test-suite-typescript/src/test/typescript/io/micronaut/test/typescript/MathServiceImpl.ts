import { Singleton } from "java:jakarta.inject";
import type { int } from "micronaut";
import type { MathService } from "./MathService";

@Singleton
export class MathServiceImpl implements MathService {

    compute(num: int): int {
        return num * 4;
    }
}
