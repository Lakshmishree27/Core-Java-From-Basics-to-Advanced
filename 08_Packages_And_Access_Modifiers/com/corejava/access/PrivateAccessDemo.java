/*
 * Topic       : Packages and Access Modifiers
 * Program     : PrivateAccessDemo.java
 * Objective   : Demonstrate that private fields and methods are accessible only
 *               within the declaring class and exposed safely via public methods.
 * Compile     : javac -d bin com/corejava/access/PrivateAccessDemo.java
 * Run         : java -cp bin com.corejava.access.PrivateAccessDemo
 * Sample Output:
 * === Private Access Modifier Demo ===
 * Account Holder    : Aarav
 * Deposited         : 1500.0
 * Current Balance   : 6500.0
 * Invalid deposit ignored. Amount must be positive.
 * Final Balance     : 6500.0
 * Direct access to private balance or validateAmount() is blocked by the compiler.
 */

package com.corejava.access;

// Helper class in the same file using private members for encapsulation
class PrivateBankAccount {

    // Private fields cannot be accessed directly from outside PrivateBankAccount
    private String accountHolder;
    private double balance;

    public PrivateBankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    // Private helper method used only inside this class
    private boolean validateAmount(double amount) {
        return amount > 0;
    }

    // Public getter exposes private data safely (read-only)
    public String getAccountHolder() {
        return accountHolder;
    }

    // Public getter exposes private balance safely
    public double getBalance() {
        return balance;
    }

    // Public method modifies private balance after internal validation
    public void deposit(double amount) {
        if (validateAmount(amount)) {
            balance += amount;
            System.out.println("Deposited         : " + amount);
        } else {
            System.out.println("Invalid deposit ignored. Amount must be positive.");
        }
    }
}

public class PrivateAccessDemo {

    public static void main(String[] args) {
        System.out.println("=== Private Access Modifier Demo ===");

        PrivateBankAccount account = new PrivateBankAccount("Aarav", 5000.0);

        // Using public methods to interact with private fields
        System.out.println("Account Holder    : " + account.getAccountHolder());
        account.deposit(1500.0);
        System.out.println("Current Balance   : " + account.getBalance());

        // Validation prevents invalid state change
        account.deposit(-200.0);
        System.out.println("Final Balance     : " + account.getBalance());

        // These would fail to compile because balance and validateAmount() are private:
        // account.balance = 999999.0;
        // account.validateAmount(100.0);
        System.out.println("Direct access to private balance or validateAmount() is blocked by the compiler.");
    }
}
