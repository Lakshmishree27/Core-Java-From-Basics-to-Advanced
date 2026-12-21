/*
 * Topic      : Mini Projects
 * Program    : AtmSimulation.java
 * Objective  : Build a console ATM simulation featuring PIN authentication (3 attempts),
 *              balance check, deposit, withdrawal, mini statement, and PIN change.
 * Compile    : javac AtmSimulation.java
 * Run        : java AtmSimulation
 * Sample Input:
 * 1234
 * 1
 * 2
 * 1000
 * 3
 * 400
 * 4
 * 5
 * 1234
 * 4321
 * 6
 * Sample Output:
 * === ATM Simulation ===
 * Default Demo PIN: 1234
 * Enter 4-digit PIN: 1234
 * Login successful!
 *
 * --- ATM Menu ---
 * 1. Check Balance
 * 2. Deposit Money
 * 3. Withdraw Money
 * 4. Mini Statement
 * 5. Change PIN
 * 6. Exit
 * Enter choice: 1
 * Available Balance: $5000.00
 *
 * ...
 * Enter choice: 2
 * Enter deposit amount: 1000
 * Deposited $1000.00. New Balance: $6000.00
 *
 * ...
 * Enter choice: 3
 * Enter withdrawal amount: 400
 * Please collect your cash: $400.00. New Balance: $5600.00
 *
 * ...
 * Enter choice: 4
 * --- Mini Statement ---
 *   - Initial Balance: $5000.00
 *   - Deposited: +$1000.00 (Balance: $6000.00)
 *   - Withdrew : -$400.00 (Balance: $5600.00)
 *
 * ...
 * Enter choice: 5
 * Enter current PIN: 1234
 * Enter new 4-digit PIN: 4321
 * PIN changed successfully!
 *
 * ...
 * Enter choice: 6
 * Thank you for using the ATM. Please take your card!
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Unique helper class representing the ATM user's account state
class AtmAccountState {
    private String pin;
    private double balance;
    private final List<String> statement = new ArrayList<String>();

    public AtmAccountState(String initialPin, double initialBalance) {
        this.pin = initialPin;
        this.balance = initialBalance;
        statement.add(String.format("Initial Balance: $%.2f", initialBalance));
    }

    public boolean verifyPin(String inputPin) {
        return pin.equals(inputPin);
    }

    public void setPin(String newPin) {
        this.pin = newPin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        statement.add(String.format("Deposited: +$%.2f (Balance: $%.2f)", amount, balance));
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        statement.add(String.format("Withdrew : -$%.2f (Balance: $%.2f)", amount, balance));
        return true;
    }

    public void printMiniStatement() {
        System.out.println("--- Mini Statement ---");
        int start = Math.max(0, statement.size() - 5); // Show latest 5 transactions
        for (int i = start; i < statement.size(); i++) {
            System.out.println("  - " + statement.get(i));
        }
    }
}

public class AtmSimulation {
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }

    private static double readPositiveAmount(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double amount = Double.parseDouble(scanner.nextLine().trim());
                if (amount > 0) {
                    return amount;
                }
                System.out.println("Amount must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a numeric value.");
            }
        }
    }

    private static boolean authenticate(Scanner scanner, AtmAccountState account) {
        final int maxAttempts = 3;
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.print("Enter 4-digit PIN: ");
            String entered = scanner.nextLine().trim();
            if (account.verifyPin(entered)) {
                System.out.println("Login successful!");
                return true;
            }
            System.out.println("Incorrect PIN. Attempts left: " + (maxAttempts - attempt));
        }
        System.out.println("Too many failed attempts. Card temporarily blocked.");
        return false;
    }

    private static void changePin(Scanner scanner, AtmAccountState account) {
        System.out.print("Enter current PIN: ");
        String currentPin = scanner.nextLine().trim();
        if (!account.verifyPin(currentPin)) {
            System.out.println("Current PIN is incorrect.");
            return;
        }
        System.out.print("Enter new 4-digit PIN: ");
        String newPin = scanner.nextLine().trim();
        if (!newPin.matches("\\d{4}")) {
            System.out.println("PIN must contain exactly 4 digits.");
            return;
        }
        account.setPin(newPin);
        System.out.println("PIN changed successfully!");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AtmAccountState account = new AtmAccountState("1234", 5000.0);

        System.out.println("=== ATM Simulation ===");
        System.out.println("Default Demo PIN: 1234");

        if (!authenticate(scanner, account)) {
            scanner.close();
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Mini Statement");
            System.out.println("5. Change PIN");
            System.out.println("6. Exit");

            int choice = readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1:
                    System.out.printf("Available Balance: $%.2f%n", account.getBalance());
                    break;
                case 2: {
                    double amount = readPositiveAmount(scanner, "Enter deposit amount: ");
                    account.deposit(amount);
                    System.out.printf("Deposited $%.2f. New Balance: $%.2f%n", amount, account.getBalance());
                    break;
                }
                case 3: {
                    double amount = readPositiveAmount(scanner, "Enter withdrawal amount: ");
                    if (account.withdraw(amount)) {
                        System.out.printf("Please collect your cash: $%.2f. New Balance: $%.2f%n",
                            amount, account.getBalance());
                    } else {
                        System.out.printf("Insufficient balance. Available: $%.2f%n", account.getBalance());
                    }
                    break;
                }
                case 4:
                    account.printMiniStatement();
                    break;
                case 5:
                    changePin(scanner, account);
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using the ATM. Please take your card!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 6.");
            }
        }
        scanner.close();
    }
}
