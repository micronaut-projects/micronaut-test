import { Requires } from "java:io.micronaut.context.annotation";
import { Singleton } from "java:jakarta.inject";

export abstract class MyService {
    abstract describe(): string;
}

@Singleton
@Requires({ property: "foo.bar", value: "stuff" })
export class MyServiceStuff extends MyService {
    describe(): string {
        return "stuff";
    }
}

@Singleton
@Requires({ property: "foo.bar", value: "changed" })
export class MyServiceChanged extends MyService {
    describe(): string {
        return "changed";
    }
}
