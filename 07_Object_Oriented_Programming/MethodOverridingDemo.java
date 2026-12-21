/*
 * Topic         : Object-Oriented Programming
 * Program       : MethodOverridingDemo.java
 * Objective     : Demonstrate method overriding where subclasses provide their own
 *                 implementation of a superclass method using @Override.
 * Compile       : javac MethodOverridingDemo.java
 * Run           : java MethodOverridingDemo
 * Sample Output :
 * Generic notification sent.
 * Email sent: Your order has shipped!
 * SMS sent: Your OTP is 482910.
 */

class OverrideNotifier {
    void send(String message) {
        System.out.println("Generic notification sent.");
    }
}

class OverrideEmailNotifier extends OverrideNotifier {
    // @Override asks the compiler to verify that the method signature matches the parent
    @Override
    void send(String message) {
        System.out.println("Email sent: " + message);
    }
}

class OverrideSmsNotifier extends OverrideNotifier {
    @Override
    void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}

public class MethodOverridingDemo {
    public static void main(String[] args) {
        OverrideNotifier generic = new OverrideNotifier();
        OverrideNotifier email = new OverrideEmailNotifier();
        OverrideNotifier sms = new OverrideSmsNotifier();

        generic.send("Hello");
        email.send("Your order has shipped!");
        sms.send("Your OTP is 482910.");
    }
}
