/*
 * Topic      : JDBC (Java Database Connectivity)
 * Program    : SelectRecordsDemo.java
 * Objective  : Demonstrate reading and sorting records from a database table using
 *              PreparedStatement and ResultSet with formatted table output.
 * Compile    : javac SelectRecordsDemo.java
 * Run        : java -cp .;mysql-connector-j.jar SelectRecordsDemo
 * Sample Output (without driver JAR on classpath):
 * === JDBC Select Records Demo ===
 * [Setup Required] JDBC driver JAR not found: com.mysql.cj.jdbc.Driver
 *   Add a JDBC driver JAR (e.g., MySQL Connector/J) to the classpath and ensure the DB is running.
 *
 * Sample Output (with running DB and populated 'students' table):
 * === JDBC Select Records Demo ===
 * ID    Name            Marks
 * ----------------------------
 * 2     Neha            95
 * 1     Priya           92
 * 3     Karan           74
 * Total records displayed: 3
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SelectRecordsDemo {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/core_java_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "your_password";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC Select Records Demo ===");

        String selectSql = "SELECT id, name, marks FROM students ORDER BY marks DESC";

        try {
            Class.forName(DRIVER_CLASS);
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
                 PreparedStatement ps = conn.prepareStatement(selectSql);
                 ResultSet rs = ps.executeQuery()) {

                System.out.printf("%-5s %-15s %s%n", "ID", "Name", "Marks");
                System.out.println("----------------------------");

                int count = 0;
                while (rs.next()) {
                    count++;
                    System.out.printf("%-5d %-15s %d%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("marks"));
                }
                System.out.println("Total records displayed: " + count);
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
