package com.project.app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;

@SpringBootTest(classes = AppMainApplication.class)
public class H2DatabaseStructureTest {

    private final DataSource dataSource;

    @Autowired
    public H2DatabaseStructureTest(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Test
    void printBookTableStructure() throws Exception {
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            ResultSet tables = metaData.getTables(null, null, "%", new String[]{"TABLE"});

            boolean bookTableFound = false;

            while (tables.next()) {
                String tableName = tables.getString("TABLE_NAME");
                if ("BOOK".equalsIgnoreCase(tableName)) {
                    bookTableFound = true;
                    System.out.println("\n===== BOOK Table Structure =====");

                    ResultSet columns = metaData.getColumns(null, null, tableName, "%");
                    while (columns.next()) {
                        String columnName = columns.getString("COLUMN_NAME");
                        String columnType = columns.getString("TYPE_NAME");
                        String nullable = columns.getInt("NULLABLE") == 0 ? "NO" : "YES";
                        System.out.println("Column: " + columnName + ", Type: " + columnType + ", Nullable: " + nullable);
                    }

                    ResultSet primaryKeys = metaData.getPrimaryKeys(null, null, tableName);
                    System.out.print("Primary Key(s): ");
                    while (primaryKeys.next()) {
                        System.out.print(primaryKeys.getString("COLUMN_NAME") + " ");
                    }
                    System.out.println("\n===== End of BOOK Table Structure =====\n");
                    break;
                }
            }

            if (!bookTableFound) {
                System.out.println("⚠️ BOOK table does not exist in the H2 database.");
                System.out.println("\nTroubleshooting tips:");
                System.out.println("1. Ensure your entity class is annotated with @Entity.");
                System.out.println("2. Make sure the table name matches the entity name or is properly mapped using @Table(name = \"BOOK\").");
                System.out.println("3. Verify that your application has run and initialized the schema correctly.");
                System.out.println("4. Check for any missing annotations on fields (e.g., @Id for primary key).");
                System.out.println("5. Ensure you are using the correct database configuration (H2 in-memory in this lab).");
            }
        }
    }
}
