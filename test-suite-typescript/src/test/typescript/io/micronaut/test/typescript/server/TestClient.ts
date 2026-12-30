import { MediaType } from "java:io.micronaut.http";
import { Get } from "java:io.micronaut.http.annotation";
import { Client } from "java:io.micronaut.http.client.annotation";
import { provided } from "micronaut";

@Client("/")
export abstract class TestClient {

    @Get({ uri: "/test", processes: MediaType.TEXT_PLAIN })
    test(): Promise<string> {
        return provided();
    }
}
