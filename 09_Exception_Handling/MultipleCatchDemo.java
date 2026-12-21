/*
 * Topic       : Exception Handling
 * Program     : MultipleCatchDemo.java
 * Objective   : Demonstrate handling different exception types using multiple
 *               catch blocks ordered from specific to general.
 * Compile     : javac MultipleCatchDemo.java
 * Run         : java MultipleCatchDemo
 * Sample Output:
 * === Multiple Catch Demo ===
 * Case 1: ArrayIndexOutOfBoundsException caught -> Index 5 out of bounds for length 3
 * Case 2: ArithmeticException caught -> / by zero
 * Case 3: NumberFormatException caught -> For input string: "abc"
 * All cases handled gracefully.
 */

public class MultipleCatchDemo {

    // Helper method that triggers different exceptions based on choice
    public static void runTestCase(int choice) {
        try {
            int[] numbers = {10, 20, 30};

            if (choice == 1) {
                System.out.println(numbers[5]);
            } else if (choice == 2) {
                int result = numbers[1] / 0;
                System.out.println(result);
            } else {
                int parsed = Integer.parseInt("abc");
                System.out.println(parsed);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Case " + choice + ": ArrayIndexOutOfBoundsException caught -> " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Case " + choice + ": ArithmeticException caught -> " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Case " + choice + ": NumberFormatException caught -> " + e.getMessage());
        } catch (Exception e) {
            // General catch block must always come last
            System.out.println("Case " + choice + ": General exception caught -> " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Multiple Catch Demo ===");

        runTestCase(1);
        runTestCase(2);
        runTestCase(3);

        System.out.println("All cases handled gracefully.");
    }
}
