/*
 * Topic         : Object-Oriented Programming
 * Program       : RuntimePolymorphismDemo.java
 * Objective     : Demonstrate runtime polymorphism (dynamic method dispatch) where a
 *                 parent reference invokes overridden methods based on the actual object.
 * Compile       : javac RuntimePolymorphismDemo.java
 * Run           : java RuntimePolymorphismDemo
 * Sample Output :
 * Paying 250.0 via Credit Card
 * Paying 120.5 via UPI
 * Paying 50.0 via Cash
 */

class RuntimePayment {
    void pay(double amount) {
        System.out.println("Paying " + amount + " via generic method");
    }
}

class RuntimeCreditCardPayment extends RuntimePayment {
    @Override
    void pay(double amount) {
        System.out.println("Paying " + amount + " via Credit Card");
    }
}

class RuntimeUpiPayment extends RuntimePayment {
    @Override
    void pay(double amount) {
        System.out.println("Paying " + amount + " via UPI");
    }
}

class RuntimeCashPayment extends RuntimePayment {
    @Override
    void pay(double amount) {
        System.out.println("Paying " + amount + " via Cash");
    }
}

public class RuntimePolymorphismDemo {
    public static void main(String[] args) {
        // Parent-type reference pointing to different child objects at runtime
        RuntimePayment payment;

        payment = new RuntimeCreditCardPayment();
        payment.pay(250.0);

        payment = new RuntimeUpiPayment();
        payment.pay(120.5);

        payment = new RuntimeCashPayment();
        payment.pay(50.0);
    }
}
