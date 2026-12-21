/*
 * Topic      : JDBC (Java Database Connectivity)
 * Program    : TransactionManagementDemo.java
 * Objective  : Demonstrate atomic JDBC transactions using setAutoCommit(false),
 *              Savepoint, rollback(savepoint), rollback(), and commit().
 * Compile    : javac TransactionManagementDemo.java
 * Run        : java -cp .;mysql-connector-j.jar TransactionManagementDemo
 * Sample Output (without driver JAR on classpath):
 * === JDBC Transaction Management Demo ===
 * [Setup Required] JDBC driver JAR not found: com.mysql.cj.jdbc.Driver
 *   Add a JDBC driver JAR (e.g., MySQL Connector/J) to the classpath and start your DB server.
 *
 * Sample Output (with running DB and 'accounts' table):
 * === JDBC Transaction Management Demo ===
 * Auto-commit disabled. Starting bank transfer transaction...
 * Step 1: Debited 500 from account 101.
 * Savepoint 'AfterDebit' created.
 * Step 2: Optional bonus failed -> rolling back to savepoint only.
 * Step 3: Credited 500 to account 102.
 * Transaction committed successfully!
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Savepoint;

public class TransactionManagementDemo {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/core_java_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "your_password";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC Transaction Management Demo ===");

        String debitSql = "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";
        String creditSql = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";
        Connection conn = null;

        try {
            Class.forName(DRIVER_CLASS);
            conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);

            // Turn off auto-commit so multiple statements form one atomic transaction
            conn.setAutoCommit(false);
            System.out.println("Auto-commit disabled. Starting bank transfer transaction...");

            // Step 1: Debit sender account
            try (PreparedStatement debitStmt = conn.prepareStatement(debitSql)) {
                debitStmt.setDouble(1, 500.0);
                debitStmt.setInt(2, 101);
                debitStmt.executeUpdate();
                System.out.println("Step 1: Debited 500 from account 101.");
            }

            // Create a savepoint after the debit succeeds
            Savepoint afterDebit = conn.setSavepoint("AfterDebit");
            System.out.println("Savepoint 'AfterDebit' created.");

            // Step 2: Simulate an optional step that fails and rolls back only to the savepoint
            boolean optionalBonusSucceeded = false;
            if (!optionalBonusSucceeded) {
                conn.rollback(afterDebit);
                System.out.println("Step 2: Optional bonus failed -> rolling back to savepoint only.");
            }

            // Step 3: Credit receiver account
            try (PreparedStatement creditStmt = conn.prepareStatement(creditSql)) {
                creditStmt.setDouble(1, 500.0);
                creditStmt.setInt(2, 102);
                creditStmt.executeUpdate();
                System.out.println("Step 3: Credited 500 to account 102.");
            }

            // Commit all changes permanently
            conn.commit();
            System.out.println("Transaction committed successfully!");
        } catch (ClassNotFoundException e) {
            System.out.println("[Setup Required] JDBC driver JAR not found: " + e.getMessage());
            System.out.println("  Add a JDBC driver JAR (e.g., MySQL Connector/J) to the classpath and start your DB server.");
        } catch (SQLException e) {
            System.out.println("[Database Error] " + e.getMessage());
            if (conn != null) {
                try {
                    // Roll back the entire transaction if an unexpected error occurs
                    conn.rollback();
                    System.out.println("Transaction rolled back to preserve data consistency.");
                } catch (SQLException rollbackEx) {
                    System.out.println("Rollback failed: " + rollbackEx.getMessage());
                }
            }
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException closeEx) {
                    System.out.println("Error closing connection: " + closeEx.getMessage());
                }
            }
        }
    }
}
