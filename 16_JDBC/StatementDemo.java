/*
 * Topic      : JDBC (Java Database Connectivity)
 * Program    : StatementDemo.java
 * Objective  : Demonstrate using java.sql.Statement to run DDL (CREATE TABLE) and static
 *              queries while explaining why PreparedStatement is preferred for user input.
 * Compile    : javac StatementDemo.java
 * Run        : java -cp .;mysql-connector-j.jar StatementDemo
 * Sample Output (without driver JAR on classpath):
 * === JDBC Statement Demo ===
 * [Setup Required] JDBC driver JAR not found: com.mysql.cj.jdbc.Driver
 *   Provide a JDBC driver JAR (e.g., MySQL Connector/J) on the classpath and a running DB server.
 *
 * Sample Output (with running DB):
 * === JDBC Statement Demo ===
 * Table 'students' verified/created successfully.
 * Total students in table: 0
 * Tip: Use PreparedStatement whenever SQL includes user-supplied values.
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementDemo {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/core_java_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "your_password";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC Statement Demo ===");

        String createTableSql =
            "CREATE TABLE IF NOT EXISTS students ("
            + "id INT PRIMARY KEY AUTO_INCREMENT, "
            + "name VARCHAR(100) NOT NULL, "
            + "marks INT NOT NULL)";

        String countSql = "SELECT COUNT(*) AS total FROM students";

        try {
            Class.forName(DRIVER_CLASS);
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
                 Statement stmt = conn.createStatement()) {

                // execute() handles DDL statements like CREATE TABLE
                stmt.execute(createTableSql);
                System.out.println("Table 'students' verified/created successfully.");

                // executeQuery() runs a SELECT and returns a ResultSet
                try (ResultSet rs = stmt.executeQuery(countSql)) {
                    if (rs.next()) {
                        System.out.println("Total students in table: " + rs.getInt("total"));
                    }
                }
                System.out.println("Tip: Use PreparedStatement whenever SQL includes user-supplied values.");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("[Setup Required] JDBC driver JAR not found: " + e.getMessage());
            System.out.println("  Provide a JDBC driver JAR (e.g., MySQL Connector/J) on the classpath and a running DB server.");
        } catch (SQLException e) {
            System.out.println("[Database Error] " + e.getMessage());
            System.out.println("  Make sure the DB server is running and core_java_db exists.");
        }
    }
}
