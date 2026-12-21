/*
 * Topic      : JDBC (Java Database Connectivity)
 * Program    : DatabaseConnectionDemo.java
 * Objective  : Demonstrate opening and closing a JDBC database connection safely using
 *              try-with-resources with placeholder credentials and clear error guidance.
 * Compile    : javac DatabaseConnectionDemo.java
 * Run        : java -cp .;mysql-connector-j.jar DatabaseConnectionDemo
 *              (On Linux/macOS use ':' instead of ';')
 * Sample Output (without driver JAR on classpath):
 * === JDBC Database Connection Demo ===
 * Attempting to load MySQL JDBC driver...
 * [Setup Required] JDBC driver JAR not found: com.mysql.cj.jdbc.Driver
 *   1. Download the JDBC driver JAR (e.g., MySQL Connector/J).
 *   2. Ensure your database server is running and 'core_java_db' exists.
 *   3. Run with: java -cp .;mysql-connector-j.jar DatabaseConnectionDemo
 *
 * Sample Output (with running DB and valid credentials):
 * === JDBC Database Connection Demo ===
 * Attempting to load MySQL JDBC driver...
 * Driver loaded successfully!
 * Connected to database: core_java_db
 * Connection is valid  : true
 * Connection closed cleanly via try-with-resources.
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnectionDemo {
    // Placeholder connection settings - replace with your real local DB details
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/core_java_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "your_password";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC Database Connection Demo ===");
        System.out.println("Attempting to load MySQL JDBC driver...");

        try {
            // Explicitly load driver class (optional on JDBC 4.0+, helpful for clarity)
            Class.forName(DRIVER_CLASS);
            System.out.println("Driver loaded successfully!");

            // try-with-resources automatically closes the Connection
            try (Connection connection = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD)) {
                System.out.println("Connected to database: " + connection.getCatalog());
                System.out.println("Connection is valid  : " + connection.isValid(2));
            }
            System.out.println("Connection closed cleanly via try-with-resources.");
        } catch (ClassNotFoundException e) {
            System.out.println("[Setup Required] JDBC driver JAR not found: " + e.getMessage());
            System.out.println("  1. Download the JDBC driver JAR (e.g., MySQL Connector/J).");
            System.out.println("  2. Ensure your database server is running and 'core_java_db' exists.");
            System.out.println("  3. Run with: java -cp .;mysql-connector-j.jar DatabaseConnectionDemo");
        } catch (SQLException e) {
            System.out.println("[Database Error] Could not connect: " + e.getMessage());
            System.out.println("  Verify the DB server is running, URL is correct, and credentials match.");
        }
    }
}
