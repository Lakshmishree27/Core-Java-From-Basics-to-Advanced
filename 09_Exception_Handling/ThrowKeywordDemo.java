/*
 * Topic       : Exception Handling
 * Program     : ThrowKeywordDemo.java
 * Objective   : Demonstrate explicitly throwing an exception using the 'throw'
 *               keyword to enforce validation rules.
 * Compile     : javac ThrowKeywordDemo.java
 * Run         : java ThrowKeywordDemo
 * Sample Output:
 * === Throw Keyword Demo ===
 * Checking age: 21
 * Eligible to vote!
 * Checking age: 15
 * Validation error: Age must be at least 18 to vote.
 * Program continued after handling thrown exception.
 */

public class ThrowKeywordDemo {

    public static void checkVotingEligibility(int age) {
        System.out.println("Checking age: " + age);

        if (age < 18) {
            // Explicitly throw an exception with a clear error message
            throw new IllegalArgumentException("Age must be at least 18 to vote.");
        }

        System.out.println("Eligible to vote!");
    }

    public static void main(String[] args) {
        System.out.println("=== Throw Keyword Demo ===");

        try {
            checkVotingEligibility(21);
            checkVotingEligibility(15);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        }

        System.out.println("Program continued after handling thrown exception.");
    }
}
