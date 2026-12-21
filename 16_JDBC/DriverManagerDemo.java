/*
 * Topic      : JDBC (Java Database Connectivity)
 * Program    : DriverManagerDemo.java
 * Objective  : Show how java.sql.DriverManager manages registered drivers, sets login
 *              timeout, and resolves a driver matching a JDBC URL.
 * Compile    : javac DriverManagerDemo.java
 * Run        : java -cp .;mysql-connector-j.jar DriverManagerDemo
 * Sample Output (without driver JAR on classpath):
 * === DriverManager Demo ===
 * Login timeout set to : 5 seconds
 * Registered JDBC drivers: 0
 * [Setup Required] No JDBC driver found for URL: jdbc:mysql://localhost:3306/core_java_db
 *   Add a JDBC driver JAR (e.g., MySQL Connector/J) to the classpath and ensure the DB is running.
 *
 * Sample Output (with MySQL driver JAR on classpath):
 * === DriverManager Demo ===
 * Login timeout set to : 5 seconds
 * Registered JDBC drivers: 1
 *   - com.mysql.cj.jdbc.Driver (version 8.x)
 * Matched driver class : com.mysql.cj.jdbc.Driver
 */

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Enumeration;

public class DriverManagerDemo {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/core_java_db";

    public static void main(String[] args) {
        System.out.println("=== DriverManager Demo ===");

        // Configure maximum seconds DriverManager waits while attempting a connection
        DriverManager.setLoginTimeout(5);
        System.out.println("Login timeout set to : " + DriverManager.getLoginTimeout() + " seconds");

        // List all drivers automatically registered via JDBC 4.0 ServiceLoader
        Enumeration<Driver> drivers = DriverManager.getDrivers();
        int count = 0;
        while (drivers.hasMoreElements()) {
            Driver driver = drivers.nextElement();
            if (count == 0) {
                System.out.println("Registered JDBC drivers:");
            }
            System.out.println("  - " + driver.getClass().getName()
                + " (version " + driver.getMajorVersion() + "." + driver.getMinorVersion() + ")");
            count++;
        }

        if (count == 0) {
            System.out.println("Registered JDBC drivers: 0");
        }

        try {
            // Find the driver that accepts our JDBC URL
            Driver matched = DriverManager.getDriver(JDBC_URL);
            System.out.println("Matched driver class : " + matched.getClass().getName());
        } catch (SQLException e) {
            System.out.println("[Setup Required] No JDBC driver found for URL: " + JDBC_URL);
            System.out.println("  Add a JDBC driver JAR (e.g., MySQL Connector/J) to the classpath and ensure the DB is running.");
        }
    }
}
