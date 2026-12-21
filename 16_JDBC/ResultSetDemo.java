/*
 * Topic      : JDBC (Java Database Connectivity)
 * Program    : ResultSetDemo.java
 * Objective  : Demonstrate iterating through rows in a ResultSet, reading columns by name,
 *              and inspecting column headers dynamically using ResultSetMetaData.
 * Compile    : javac ResultSetDemo.java
 * Run        : java -cp .;mysql-connector-j.jar ResultSetDemo
 * Sample Output (without driver JAR on classpath):
 * === JDBC ResultSet & ResultSetMetaData Demo ===
 * [Setup Required] JDBC driver JAR not found: com.mysql.cj.jdbc.Driver
 *   Add a JDBC driver JAR (e.g., MySQL Connector/J) to the classpath and run a DB server.
 *
 * Sample Output (with running DB and populated 'students' table):
 * === JDBC ResultSet & ResultSetMetaData Demo ===
 * Columns (3): id (INT) | name (VARCHAR) | marks (INT)
 * ----------------------------------------------
 * ID: 1 | Name: Ananya | Marks: 91
 * ID: 2 | Name: Rohan  | Marks: 76
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class ResultSetDemo {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/core_java_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "your_password";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC ResultSet & ResultSetMetaData Demo ===");

        String query = "SELECT id, name, marks FROM students";

        try {
            Class.forName(DRIVER_CLASS);
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(query)) {

                // Inspect column metadata dynamically (column indexes start at 1 in JDBC)
                ResultSetMetaData meta = rs.getMetaData();
                int colCount = meta.getColumnCount();
                System.out.print("Columns (" + colCount + "): ");
                for (int i = 1; i <= colCount; i++) {
                    if (i > 1) {
                        System.out.print(" | ");
                    }
                    System.out.print(meta.getColumnName(i) + " (" + meta.getColumnTypeName(i) + ")");
                }
                System.out.println();
                System.out.println("----------------------------------------------");

                // Cursor starts before the first row; rs.next() advances row by row
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    int marks = rs.getInt("marks");
                    System.out.printf("ID: %d | Name: %-6s | Marks: %d%n", id, name, marks);
                }
            }
        } catch (ClassNotFoundException e) {
            System.out.println("[Setup Required] JDBC driver JAR not found: " + e.getMessage());
            System.out.println("  Add a JDBC driver JAR (e.g., MySQL Connector/J) to the classpath and run a DB server.");
        } catch (SQLException e) {
            System.out.println("[Database Error] " + e.getMessage());
            System.out.println("  Ensure the DB server is running and the 'students' table exists.");
        }
    }
}
