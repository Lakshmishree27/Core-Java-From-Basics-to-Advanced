/*
 * Topic      : JDBC (Java Database Connectivity)
 * Program    : UpdateRecordsDemo.java
 * Objective  : Demonstrate updating existing records safely using PreparedStatement
 *              and checking the number of affected rows.
 * Compile    : javac UpdateRecordsDemo.java
 * Run        : java -cp .;mysql-connector-j.jar UpdateRecordsDemo
 * Sample Output (without driver JAR on classpath):
 * === JDBC Update Records Demo ===
 * [Setup Required] JDBC driver JAR not found: com.mysql.cj.jdbc.Driver
 *   Add a JDBC driver JAR (e.g., MySQL Connector/J) to the classpath and ensure the DB is running.
 *
 * Sample Output (with running DB and student 'Priya'):
 * === JDBC Update Records Demo ===
 * Updated marks for 'Priya' to 92. Rows affected: 1
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateRecordsDemo {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/core_java_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "your_password";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC Update Records Demo ===");

        // Always include a WHERE clause in UPDATE to avoid modifying every row
        String updateSql = "UPDATE students SET marks = ? WHERE name = ?";

        try {
            Class.forName(DRIVER_CLASS);
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
                 PreparedStatement ps = conn.prepareStatement(updateSql)) {

                ps.setInt(1, 92);
                ps.setString(2, "Priya");

                int rowsAffected = ps.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("Updated marks for 'Priya' to 92. Rows affected: " + rowsAffected);
                } else {
                    System.out.println("No matching record found for 'Priya'.");
                }
            }
        } catch (ClassNotFoundException e) {
            System.out.println("[Setup Required] JDBC driver JAR not found: " + e.getMessage());
            System.out.println("  Add a JDBC driver JAR (e.g., MySQL Connector/J) to the classpath and ensure the DB is running.");
        } catch (SQLException e) {
            System.out.println("[Database Error] " + e.getMessage());
            System.out.println("  Ensure the DB server is running and the 'students' table exists.");
        }
    }
}
