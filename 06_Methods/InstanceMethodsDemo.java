/*
 * Topic         : Methods
 * Program       : InstanceMethodsDemo.java
 * Objective     : Demonstrate instance methods that operate on each object's own state.
 * Compile       : javac InstanceMethodsDemo.java
 * Run           : java InstanceMethodsDemo
 * Sample Output :
 * Account: Meera | Balance: 1500.0
 * Account: Arjun | Balance: 800.0
 * Deposited 500.0 to Meera
 * Withdrew 300.0 from Arjun
 * Insufficient funds for Arjun
 * Account: Meera | Balance: 2000.0
 * Account: Arjun | Balance: 500.0
 */

class InstanceBankAccount {
    private String owner;
    private double balance;

    InstanceBankAccount(String owner, double initialBalance) {
        this.owner = owner;
        this.balance = initialBalance;
    }

    // Instance methods access and modify the specific object's fields via 'this'
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited " + amount + " to " + owner);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew " + amount + " from " + owner);
        } else {
            System.out.println("Insufficient funds for " + owner);
        }
    }

    public void showBalance() {
        System.out.println("Account: " + owner + " | Balance: " + balance);
    }
}

public class InstanceMethodsDemo {
    public static void main(String[] args) {
        // Two independent objects with their own separate instance data
        InstanceBankAccount account1 = new InstanceBankAccount("Meera", 1500.0);
        InstanceBankAccount account2 = new InstanceBankAccount("Arjun", 800.0);

        account1.showBalance();
        account2.showBalance();

        // Calling instance methods affects only the target object
        account1.deposit(500.0);
        account2.withdraw(300.0);
        account2.withdraw(1000.0);

        account1.showBalance();
        account2.showBalance();
    }
}
