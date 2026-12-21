/*
 * Topic      : Mini Projects
 * Program    : BankAccountManagement.java
 * Objective  : Build a menu-driven console banking app supporting account creation,
 *              deposit, withdrawal, balance check, and viewing account summary.
 * Compile    : javac BankAccountManagement.java
 * Run        : java BankAccountManagement
 * Sample Input:
 * 1
 * 1001
 * Diya Sharma
 * 2500
 * 2
 * 1001
 * 500
 * 3
 * 1001
 * 300
 * 4
 * 1001
 * 5
 * 1001
 * 6
 * Sample Output:
 * === Bank Account Management System ===
 *
 * --- Menu ---
 * 1. Create Account
 * 2. Deposit Money
 * 3. Withdraw Money
 * 4. Check Balance
 * 5. View Account Summary
 * 6. Exit
 * Enter choice: 1
 * Enter Account Number: 1001
 * Enter Account Holder Name: Diya Sharma
 * Enter Initial Deposit: 2500
 * Account created successfully!
 *
 * ...
 * Enter choice: 2
 * Enter Account Number: 1001
 * Enter Deposit Amount: 500
 * Deposited $500.00. New Balance: $3000.00
 *
 * ...
 * Enter choice: 3
 * Enter Account Number: 1001
 * Enter Withdrawal Amount: 300
 * Withdrew $300.00. New Balance: $2700.00
 *
 * ...
 * Enter choice: 4
 * Enter Account Number: 1001
 * Current Balance for 1001: $2700.00
 *
 * ...
 * Enter choice: 5
 * Enter Account Number: 1001
 * --- Account Summary ---
 * Account Number : 1001
 * Holder Name    : Diya Sharma
 * Balance        : $2700.00
 * Recent Activity:
 *   - Account opened with $2500.00
 *   - Deposited $500.00
 *   - Withdrew $300.00
 *
 * ...
 * Enter choice: 6
 * Exiting Bank Account Management System. Goodbye!
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

// Unique helper model class for BankAccountManagement
class BamAccount {
    private final int accountNumber;
    private final String holderName;
    private double balance;
    private final List<String> history = new ArrayList<String>();

    public BamAccount(int accountNumber, String holderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialDeposit;
        history.add(String.format("Account opened with $%.2f", initialDeposit));
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public List<String> getHistory() {
        return history;
    }

    public void deposit(double amount) {
        balance += amount;
        history.add(String.format("Deposited $%.2f", amount));
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        history.add(String.format("Withdrew $%.2f", amount));
        return true;
    }
}

public class BankAccountManagement {
    private static final Map<Integer, BamAccount> accounts = new HashMap<Integer, BamAccount>();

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

    private static double readPositiveAmount(Scanner scanner, String prompt, boolean allowZero) {
        while (true) {
            System.out.print(prompt);
            try {
                double amount = Double.parseDouble(scanner.nextLine().trim());
                if (allowZero ? amount >= 0 : amount > 0) {
                    return amount;
                }
                System.out.println(allowZero ? "Amount cannot be negative." : "Amount must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a numeric value.");
            }
        }
    }

    private static BamAccount findAccount(Scanner scanner) {
        int accNo = readInt(scanner, "Enter Account Number: ");
        BamAccount account = accounts.get(accNo);
        if (account == null) {
            System.out.println("Account not found.");
        }
        return account;
    }

    private static void createAccount(Scanner scanner) {
        int accNo = readInt(scanner, "Enter Account Number: ");
        if (accounts.containsKey(accNo)) {
            System.out.println("Account number " + accNo + " already exists.");
            return;
        }
        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Holder name cannot be empty.");
            return;
        }
        double initialDeposit = readPositiveAmount(scanner, "Enter Initial Deposit: ", true);
        accounts.put(accNo, new BamAccount(accNo, name, initialDeposit));
        System.out.println("Account created successfully!");
    }

    private static void depositMoney(Scanner scanner) {
        BamAccount account = findAccount(scanner);
        if (account == null) {
            return;
        }
        double amount = readPositiveAmount(scanner, "Enter Deposit Amount: ", false);
        account.deposit(amount);
        System.out.printf("Deposited $%.2f. New Balance: $%.2f%n", amount, account.getBalance());
    }

    private static void withdrawMoney(Scanner scanner) {
        BamAccount account = findAccount(scanner);
        if (account == null) {
            return;
        }
        double amount = readPositiveAmount(scanner, "Enter Withdrawal Amount: ", false);
        if (account.withdraw(amount)) {
            System.out.printf("Withdrew $%.2f. New Balance: $%.2f%n", amount, account.getBalance());
        } else {
            System.out.printf("Insufficient balance. Available: $%.2f%n", account.getBalance());
        }
    }

    private static void checkBalance(Scanner scanner) {
        BamAccount account = findAccount(scanner);
        if (account == null) {
            return;
        }
        System.out.printf("Current Balance for %d: $%.2f%n",
            account.getAccountNumber(), account.getBalance());
    }

    private static void viewSummary(Scanner scanner) {
        BamAccount account = findAccount(scanner);
        if (account == null) {
            return;
        }
        System.out.println("--- Account Summary ---");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Holder Name    : " + account.getHolderName());
        System.out.printf("Balance        : $%.2f%n", account.getBalance());
        System.out.println("Recent Activity:");
        for (String entry : account.getHistory()) {
            System.out.println("  - " + entry);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Bank Account Management System ===");

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("--- Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. View Account Summary");
            System.out.println("6. Exit");

            int choice = readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1:
                    createAccount(scanner);
                    break;
                case 2:
                    depositMoney(scanner);
                    break;
                case 3:
                    withdrawMoney(scanner);
                    break;
                case 4:
                    checkBalance(scanner);
                    break;
                case 5:
                    viewSummary(scanner);
                    break;
                case 6:
                    running = false;
                    System.out.println("Exiting Bank Account Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 6.");
            }
        }
        scanner.close();
    }
}
