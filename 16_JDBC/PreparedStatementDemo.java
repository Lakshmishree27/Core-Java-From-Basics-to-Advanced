/*
 * Topic      : JDBC (Java Database Connectivity)
 * Program    : PreparedStatementDemo.java
 * Objective  : Demonstrate parameterized SQL queries with PreparedStatement to prevent
 *              SQL injection and improve performance via query precompilation.
 * Compile    : javac PreparedStatementDemo.java
 * Run        : java -cp .;mysql-connector-j.jar PreparedStatementDemo
 * Sample Output (without driver JAR on classpath):
 * === JDBC PreparedStatement Demo ===
 * [Setup Required] JDBC driver JAR not found: com.mysql.cj.jdbc.Driver
 *   Add a JDBC driver JAR (e.g., MySQL Connector/J) to the classpath and start the DB server.
 *
 * Sample Output (with running DB and 'students' table):
 * === JDBC PreparedStatement Demo ===
 * Inserted row using PreparedStatement. Rows affected: 1
 * Students with marks >= 80:
 *   ID: 1, Name: Ananya, Marks: 91
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PreparedStatementDemo {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/core_java_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "your_password";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC PreparedStatement Demo ===");

        // '?' placeholders safely separate SQL structure from data values
        String insertSql = "INSERT INTO students (name, marks) VALUES (?, ?)";
        String selectSql = "SELECT id, name, marks FROM students WHERE marks >= ?";

        try {
            Class.forName(DRIVER_CLASS);
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD)) {

                // 1. Parameterized INSERT
                try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                    insertStmt.setString(1, "Ananya");
                    insertStmt.setInt(2, 91);
                    int rows = insertStmt.executeUpdate();
                    System.out.println("Inserted row using PreparedStatement. Rows affected: " + rows);
                }

                // 2. Parameterized SELECT
                try (PreparedStatement selectStmt = conn.prepareStatement(selectSql)) {
                    selectStmt.setInt(1, 80);
                    System.out.println("Students with marks >= 80:");
                    try (ResultSet rs = selectStmt.executeQuery()) {
                        while (rs.next()) {
                            System.out.println("  ID: " + rs.getInt("id")
                                + ", Name: " + rs.getString("name")
                                + ", Marks: " + rs.getInt("marks"));
                        }
                    }
                }
            }
        } catch (ClassNotFoundException e) {
            System.out.println("[Setup Required] JDBC driver JAR not found: " + e.getMessage());
            System.out.println("  Add a JDBC driver JAR (e.g., MySQL Connector/J) to the classpath and start the DB server.");
        } catch (SQLException e) {
            System.out.println("[Database Error] " + e.getMessage());
            System.out.println("  Ensure the DB server is running and the 'students' table exists.");
        }
    }
}
