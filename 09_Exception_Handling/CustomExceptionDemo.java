/*
 * Topic       : Exception Handling
 * Program     : CustomExceptionDemo.java
 * Objective   : Demonstrate creating and using a custom checked exception
 *               (InsufficientBalanceException) for domain-specific validation.
 * Compile     : javac CustomExceptionDemo.java
 * Run         : java CustomExceptionDemo
 * Sample Output:
 * === Custom Exception Demo ===
 * Initial Balance: 3000.0
 * Withdrawn 1200.0. Remaining Balance: 1800.0
 * Attempting to withdraw 2500.0...
 * Custom Exception Caught: Insufficient balance! Requested 2500.0, available 1800.0.
 * Final Balance: 1800.0
 */

// Custom checked exception extending java.lang.Exception
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// Unique helper class simulating a simple bank account
class WalletAccount {
    private double balance;

    public WalletAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    // Declares our custom checked exception with 'throws'
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient balance! Requested " + amount + ", available " + balance + "."
            );
        }
        balance -= amount;
        System.out.println("Withdrawn " + amount + ". Remaining Balance: " + balance);
    }
}

public class CustomExceptionDemo {

    public static void main(String[] args) {
        System.out.println("=== Custom Exception Demo ===");

        WalletAccount wallet = new WalletAccount(3000.0);
        System.out.println("Initial Balance: " + wallet.getBalance());

        try {
            wallet.withdraw(1200.0);
            System.out.println("Attempting to withdraw 2500.0...");
            wallet.withdraw(2500.0);
        } catch (InsufficientBalanceException e) {
            System.out.println("Custom Exception Caught: " + e.getMessage());
        }

        System.out.println("Final Balance: " + wallet.getBalance());
    }
}
