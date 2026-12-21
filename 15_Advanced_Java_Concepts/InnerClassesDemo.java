/*
 * Topic      : Advanced Java Concepts
 * Program    : InnerClassesDemo.java
 * Objective  : Demonstrate a member inner class and a method-local inner class in Java.
 * Compile    : javac InnerClassesDemo.java
 * Run        : java InnerClassesDemo
 * Sample Output:
 * === Inner Classes Demo ===
 * [Member Inner Class] Account: ACC-1001, Balance: $500.00
 * [Local Inner Class] Subtotal: $100.00, Tax (8%): $8.00, Total: $108.00
 */

class IcBankAccount {
    private final String accountNumber;
    private final double balance;

    public IcBankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Member inner class: has direct access to outer class private fields
    class StatementPrinter {
        public void printSummary() {
            System.out.printf("[Member Inner Class] Account: %s, Balance: $%.2f%n",
                accountNumber, balance);
        }
    }

    // Method containing a local inner class
    public void calculateInvoice(double subtotal) {
        final double taxRate = 0.08; // Must be final or effectively final

        // Local inner class exists only inside this method
        class TaxCalculator {
            double getTax() {
                return subtotal * taxRate;
            }
        }

        TaxCalculator calculator = new TaxCalculator();
        double tax = calculator.getTax();
        System.out.printf("[Local Inner Class] Subtotal: $%.2f, Tax (8%%): $%.2f, Total: $%.2f%n",
            subtotal, tax, subtotal + tax);
    }
}

public class InnerClassesDemo {
    public static void main(String[] args) {
        System.out.println("=== Inner Classes Demo ===");

        IcBankAccount account = new IcBankAccount("ACC-1001", 500.0);

        // Creating a member inner class requires an instance of the outer class
        IcBankAccount.StatementPrinter printer = account.new StatementPrinter();
        printer.printSummary();

        // Triggers the method-local inner class
        account.calculateInvoice(100.0);
    }
}
