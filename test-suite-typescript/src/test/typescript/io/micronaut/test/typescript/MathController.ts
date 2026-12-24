import { MediaType } from "java:io.micronaut.http";
import { Controller, Get } from "java:io.micronaut.http.annotation";
import type { int } from "micronaut";
import type { MathService } from "./MathService";

@Controller("/math")
export class MathController {

    constructor(private readonly mathService: MathService) {
    }

    @Get({ uri: "/compute/{number}", processes: MediaType.TEXT_PLAIN })
    compute(number: int): string {
        return String(this.mathService.compute(number));
    }
}
