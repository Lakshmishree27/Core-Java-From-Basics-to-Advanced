/*
 * Topic         : Object-Oriented Programming
 * Program       : HierarchicalInheritanceDemo.java
 * Objective     : Demonstrate hierarchical inheritance where multiple subclasses
 *                 inherit from the same single superclass.
 * Compile       : javac HierarchicalInheritanceDemo.java
 * Run           : java HierarchicalInheritanceDemo
 * Sample Output :
 * Account Holder: Neha | Base Account Active
 * Savings Interest Rate: 4.5%
 *
 * Account Holder: Vikram | Base Account Active
 * Current Overdraft Limit: 50000.0
 */

// Shared superclass
class HierBankAccount {
    String holderName;

    HierBankAccount(String holderName) {
        this.holderName = holderName;
    }

    void showStatus() {
        System.out.println("Account Holder: " + holderName + " | Base Account Active");
    }
}

// First subclass
class HierSavingsAccount extends HierBankAccount {
    double interestRate;

    HierSavingsAccount(String holderName, double interestRate) {
        super(holderName);
        this.interestRate = interestRate;
    }

    void showInterest() {
        System.out.println("Savings Interest Rate: " + interestRate + "%");
    }
}

// Second subclass sharing the same parent
class HierCurrentAccount extends HierBankAccount {
    double overdraftLimit;

    HierCurrentAccount(String holderName, double overdraftLimit) {
        super(holderName);
        this.overdraftLimit = overdraftLimit;
    }

    void showOverdraft() {
        System.out.println("Current Overdraft Limit: " + overdraftLimit);
    }
}

public class HierarchicalInheritanceDemo {
    public static void main(String[] args) {
        HierSavingsAccount savings = new HierSavingsAccount("Neha", 4.5);
        savings.showStatus();
        savings.showInterest();

        System.out.println();

        HierCurrentAccount current = new HierCurrentAccount("Vikram", 50000.0);
        current.showStatus();
        current.showOverdraft();
    }
}
