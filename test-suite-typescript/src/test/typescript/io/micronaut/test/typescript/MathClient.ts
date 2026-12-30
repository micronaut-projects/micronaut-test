import { MediaType } from "java:io.micronaut.http";
import { Get } from "java:io.micronaut.http.annotation";
import { Client } from "java:io.micronaut.http.client.annotation";
import type { int } from "micronaut";
import { provided } from "micronaut";

@Client("/math")
export abstract class MathClient {

    @Get({ uri: "/compute/{number}", processes: MediaType.TEXT_PLAIN })
    compute(number: int): Promise<string> {
        return provided();
    }
}
