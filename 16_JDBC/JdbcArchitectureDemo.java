/*
 * Topic      : JDBC (Java Database Connectivity)
 * Program    : JdbcArchitectureDemo.java
 * Objective  : Explain the layered JDBC architecture, driver types (Type 1 to Type 4),
 *              and how the JDBC API communicates with databases (no DB needed to run).
 * Compile    : javac JdbcArchitectureDemo.java
 * Run        : java JdbcArchitectureDemo
 * Sample Output:
 * === JDBC Architecture Overview ===
 *
 *   [ Java Application ]
 *            |
 *            v
 *   [ JDBC API (java.sql / javax.sql) ]
 *            |
 *            v
 *   [ JDBC Driver Manager ]
 *            |
 *            v
 *   [ JDBC Driver (e.g., MySQL Connector/J) ]
 *            |
 *            v
 *   [ Relational Database (MySQL / PostgreSQL / Oracle) ]
 *
 * 4 Types of JDBC Drivers:
 *   Type 1 - JDBC-ODBC Bridge        : Legacy (removed in Java 8)
 *   Type 2 - Native-API Driver       : Uses vendor native C/C++ libraries
 *   Type 3 - Network Protocol Driver : Uses middleware server to translate calls
 *   Type 4 - Thin (Pure Java) Driver : Talks directly to DB over TCP/IP (Recommended!)
 *
 * Two-Tier vs Three-Tier Architecture:
 *   Two-Tier   : Java App <-> JDBC Driver <-> Database Server
 *   Three-Tier : Java App <-> Application Server (API/Business Logic) <-> Database Server
 */

public class JdbcArchitectureDemo {
    public static void main(String[] args) {
        System.out.println("=== JDBC Architecture Overview ===");
        System.out.println();
        System.out.println("  [ Java Application ]");
        System.out.println("           |");
        System.out.println("           v");
        System.out.println("  [ JDBC API (java.sql / javax.sql) ]");
        System.out.println("           |");
        System.out.println("           v");
        System.out.println("  [ JDBC Driver Manager ]");
        System.out.println("           |");
        System.out.println("           v");
        System.out.println("  [ JDBC Driver (e.g., MySQL Connector/J) ]");
        System.out.println("           |");
        System.out.println("           v");
        System.out.println("  [ Relational Database (MySQL / PostgreSQL / Oracle) ]");
        System.out.println();

        System.out.println("4 Types of JDBC Drivers:");
        System.out.println("  Type 1 - JDBC-ODBC Bridge        : Legacy (removed in Java 8)");
        System.out.println("  Type 2 - Native-API Driver       : Uses vendor native C/C++ libraries");
        System.out.println("  Type 3 - Network Protocol Driver : Uses middleware server to translate calls");
        System.out.println("  Type 4 - Thin (Pure Java) Driver : Talks directly to DB over TCP/IP (Recommended!)");
        System.out.println();

        System.out.println("Two-Tier vs Three-Tier Architecture:");
        System.out.println("  Two-Tier   : Java App <-> JDBC Driver <-> Database Server");
        System.out.println("  Three-Tier : Java App <-> Application Server (API/Business Logic) <-> Database Server");
    }
}
