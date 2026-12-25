import { Singleton } from "java:jakarta.inject";
import { DataSource } from "java:javax.sql";

@Singleton
export class Names {

    constructor(private readonly dataSource: DataSource) {
    }

    add(id: number, name: string): void {
        const connection = this.dataSource.getConnection();
        try {
            const insert = connection.prepareStatement("insert into MyTable (ID, NAME) values (?, ?)");
            insert.setInt(1, id);
            insert.setString(2, name);
            insert.executeUpdate();
        } finally {
            connection.close();
        }
    }

    all(): string[] {
        const names: string[] = [];
        const connection = this.dataSource.getConnection();
        try {
            const rows = connection.prepareStatement("select NAME from MyTable order by ID").executeQuery();
            while (rows.next()) {
                names.push(rows.getString(1)!);
            }
        } finally {
            connection.close();
        }
        return names;
    }
}
