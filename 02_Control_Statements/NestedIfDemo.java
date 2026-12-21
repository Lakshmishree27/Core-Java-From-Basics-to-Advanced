/*
 * Topic         : 02_Control_Statements
 * Program       : NestedIfDemo.java
 * Objective     : Demonstrate nested if statements to check blood donation eligibility.
 * Compile       : javac NestedIfDemo.java
 * Run           : java NestedIfDemo
 * Sample Output :
 * Age: 25, Weight: 62 kg
 * You are eligible to donate blood.
 */

public class NestedIfDemo {

    public static void main(String[] args) {
        int age = 25;
        int weight = 62;

        System.out.println("Age: " + age + ", Weight: " + weight + " kg");

        // Outer condition checks minimum age requirement.
        if (age >= 18) {
            // Inner condition checks minimum weight requirement.
            if (weight >= 50) {
                System.out.println("You are eligible to donate blood.");
            } else {
                System.out.println("Not eligible: weight must be at least 50 kg.");
            }
        } else {
            System.out.println("Not eligible: age must be at least 18 years.");
        }
    }
}
