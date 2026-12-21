/*
 * Topic      : JDBC (Java Database Connectivity)
 * Program    : DeleteRecordsDemo.java
 * Objective  : Demonstrate deleting a specific record safely using PreparedStatement
 *              with a parameterized WHERE clause.
 * Compile    : javac DeleteRecordsDemo.java
 * Run        : java -cp .;mysql-connector-j.jar DeleteRecordsDemo
 * Sample Output (without driver JAR on classpath):
 * === JDBC Delete Records Demo ===
 * [Setup Required] JDBC driver JAR not found: com.mysql.cj.jdbc.Driver
 *   Add a JDBC driver JAR (e.g., MySQL Connector/J) to the classpath and ensure the DB is running.
 *
 * Sample Output (with running DB and student ID 1):
 * === JDBC Delete Records Demo ===
 * Deleted student with ID 1. Rows affected: 1
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteRecordsDemo {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/core_java_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "your_password";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC Delete Records Demo ===");

        // Always include a WHERE clause in DELETE to avoid wiping the entire table
        String deleteSql = "DELETE FROM students WHERE id = ?";
        int targetId = 1;

        try {
            Class.forName(DRIVER_CLASS);
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
                 PreparedStatement ps = conn.prepareStatement(deleteSql)) {

                ps.setInt(1, targetId);
                int rowsAffected = ps.executeUpdate();

                if (rowsAffected > 0) {
                    System.out.println("Deleted student with ID " + targetId + ". Rows affected: " + rowsAffected);
                } else {
                    System.out.println("No student found with ID " + targetId + ".");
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
