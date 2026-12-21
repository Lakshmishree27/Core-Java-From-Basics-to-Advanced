/*
 * Topic      : JDBC (Java Database Connectivity)
 * Program    : ConnectionDemo.java
 * Objective  : Demonstrate inspecting metadata and configuring properties on a java.sql.Connection
 *              (auto-commit, read-only mode, isolation level, and DatabaseMetaData).
 * Compile    : javac ConnectionDemo.java
 * Run        : java -cp .;mysql-connector-j.jar ConnectionDemo
 * Sample Output (without driver JAR on classpath):
 * === Connection Interface & Metadata Demo ===
 * [Setup Required] JDBC driver JAR not found: com.mysql.cj.jdbc.Driver
 *   Add MySQL Connector/J (or another JDBC driver JAR) to your classpath and start the DB server.
 *
 * Sample Output (with running DB):
 * === Connection Interface & Metadata Demo ===
 * Database Product  : MySQL
 * Database Version  : 8.x
 * Auto-Commit       : true
 * Read-Only Mode    : false
 * Isolation Level   : 4
 * Is Closed (before): false
 * Is Closed (after) : true
 */

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDemo {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/core_java_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "your_password";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== Connection Interface & Metadata Demo ===");

        Connection conn = null;
        try {
            Class.forName(DRIVER_CLASS);
            conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);

            DatabaseMetaData meta = conn.getMetaData();
            System.out.println("Database Product  : " + meta.getDatabaseProductName());
            System.out.println("Database Version  : " + meta.getDatabaseProductVersion());
            System.out.println("Auto-Commit       : " + conn.getAutoCommit());
            System.out.println("Read-Only Mode    : " + conn.isReadOnly());
            System.out.println("Isolation Level   : " + conn.getTransactionIsolation());
            System.out.println("Is Closed (before): " + conn.isClosed());
        } catch (ClassNotFoundException e) {
            System.out.println("[Setup Required] JDBC driver JAR not found: " + e.getMessage());
            System.out.println("  Add MySQL Connector/J (or another JDBC driver JAR) to your classpath and start the DB server.");
        } catch (SQLException e) {
            System.out.println("[Database Error] " + e.getMessage());
            System.out.println("  Ensure your DB server is running and credentials/URL are updated.");
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                    System.out.println("Is Closed (after) : " + conn.isClosed());
                } catch (SQLException e) {
                    System.out.println("Failed to close connection: " + e.getMessage());
                }
            }
        }
    }
}
