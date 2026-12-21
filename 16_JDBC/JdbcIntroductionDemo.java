/*
 * Topic      : JDBC (Java Database Connectivity)
 * Program    : JdbcIntroductionDemo.java
 * Objective  : Introduce JDBC concepts, key interfaces/classes, and the 5 standard
 *              steps required to execute a database query from Java (no DB needed to run).
 * Compile    : javac JdbcIntroductionDemo.java
 * Run        : java JdbcIntroductionDemo
 * Sample Output:
 * === Introduction to JDBC ===
 * What is JDBC?
 *   JDBC (Java Database Connectivity) is a standard Java API (java.sql)
 *   that lets Java applications connect to and interact with relational databases.
 *
 * Core Components in java.sql:
 *   1. DriverManager      - Manages JDBC drivers and creates connections
 *   2. Connection         - Represents an active session with the database
 *   3. Statement          - Executes static SQL queries
 *   4. PreparedStatement  - Executes parameterized, SQL-injection-safe queries
 *   5. ResultSet          - Holds rows returned by a SELECT query
 *   6. SQLException       - Reports database access errors
 *
 * The 5 Classic Steps of JDBC:
 *   Step 1: Load the JDBC driver class (e.g., com.mysql.cj.jdbc.Driver)
 *   Step 2: Open a Connection using DriverManager.getConnection(url, user, pass)
 *   Step 3: Create a Statement or PreparedStatement object
 *   Step 4: Execute SQL (executeQuery for SELECT, executeUpdate for INSERT/UPDATE/DELETE)
 *   Step 5: Process the ResultSet and close resources (use try-with-resources)
 *
 * Example URL formats:
 *   MySQL      : jdbc:mysql://localhost:3306/core_java_db
 *   PostgreSQL : jdbc:postgresql://localhost:5432/core_java_db
 *   SQLite     : jdbc:sqlite:core_java_db.sqlite
 */

public class JdbcIntroductionDemo {
    public static void main(String[] args) {
        System.out.println("=== Introduction to JDBC ===");
        System.out.println("What is JDBC?");
        System.out.println("  JDBC (Java Database Connectivity) is a standard Java API (java.sql)");
        System.out.println("  that lets Java applications connect to and interact with relational databases.");
        System.out.println();

        System.out.println("Core Components in java.sql:");
        System.out.println("  1. DriverManager      - Manages JDBC drivers and creates connections");
        System.out.println("  2. Connection         - Represents an active session with the database");
        System.out.println("  3. Statement          - Executes static SQL queries");
        System.out.println("  4. PreparedStatement  - Executes parameterized, SQL-injection-safe queries");
        System.out.println("  5. ResultSet          - Holds rows returned by a SELECT query");
        System.out.println("  6. SQLException       - Reports database access errors");
        System.out.println();

        System.out.println("The 5 Classic Steps of JDBC:");
        System.out.println("  Step 1: Load the JDBC driver class (e.g., com.mysql.cj.jdbc.Driver)");
        System.out.println("  Step 2: Open a Connection using DriverManager.getConnection(url, user, pass)");
        System.out.println("  Step 3: Create a Statement or PreparedStatement object");
        System.out.println("  Step 4: Execute SQL (executeQuery for SELECT, executeUpdate for INSERT/UPDATE/DELETE)");
        System.out.println("  Step 5: Process the ResultSet and close resources (use try-with-resources)");
        System.out.println();

        System.out.println("Example URL formats:");
        System.out.println("  MySQL      : jdbc:mysql://localhost:3306/core_java_db");
        System.out.println("  PostgreSQL : jdbc:postgresql://localhost:5432/core_java_db");
        System.out.println("  SQLite     : jdbc:sqlite:core_java_db.sqlite");
    }
}
