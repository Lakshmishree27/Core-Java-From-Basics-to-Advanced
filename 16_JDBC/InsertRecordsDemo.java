/*
 * Topic      : JDBC (Java Database Connectivity)
 * Program    : InsertRecordsDemo.java
 * Objective  : Demonstrate inserting single and batched records into a database table
 *              using PreparedStatement.executeUpdate() and executeBatch().
 * Compile    : javac InsertRecordsDemo.java
 * Run        : java -cp .;mysql-connector-j.jar InsertRecordsDemo
 * Sample Output (without driver JAR on classpath):
 * === JDBC Insert Records Demo ===
 * [Setup Required] JDBC driver JAR not found: com.mysql.cj.jdbc.Driver
 *   Include a JDBC driver JAR (e.g., MySQL Connector/J) on the classpath and start your DB server.
 *
 * Sample Output (with running DB and 'students' table):
 * === JDBC Insert Records Demo ===
 * Single insert affected rows: 1
 * Batch insert executed for 2 rows. Total inserted: 2
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertRecordsDemo {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/core_java_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "your_password";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC Insert Records Demo ===");

        String insertSql = "INSERT INTO students (name, marks) VALUES (?, ?)";

        try {
            Class.forName(DRIVER_CLASS);
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
                 PreparedStatement ps = conn.prepareStatement(insertSql)) {

                // 1. Insert a single record
                ps.setString(1, "Priya");
                ps.setInt(2, 88);
                int singleCount = ps.executeUpdate();
                System.out.println("Single insert affected rows: " + singleCount);

                // 2. Insert multiple records efficiently as a batch
                String[] names = {"Karan", "Neha"};
                int[] scores = {74, 95};
                for (int i = 0; i < names.length; i++) {
                    ps.setString(1, names[i]);
                    ps.setInt(2, scores[i]);
                    ps.addBatch();
                }

                int[] results = ps.executeBatch();
                System.out.println("Batch insert executed for " + results.length
                    + " rows. Total inserted: " + results.length);
            }
        } catch (ClassNotFoundException e) {
            System.out.println("[Setup Required] JDBC driver JAR not found: " + e.getMessage());
            System.out.println("  Include a JDBC driver JAR (e.g., MySQL Connector/J) on the classpath and start your DB server.");
        } catch (SQLException e) {
            System.out.println("[Database Error] " + e.getMessage());
            System.out.println("  Ensure the DB server is running and the 'students' table exists.");
        }
    }
}
