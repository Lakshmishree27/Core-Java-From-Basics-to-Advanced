/*
 * Topic       : Exception Handling
 * Program     : UncheckedExceptionsDemo.java
 * Objective   : Demonstrate four common unchecked (runtime) exceptions:
 *               ArithmeticException, NullPointerException,
 *               ArrayIndexOutOfBoundsException, and NumberFormatException.
 * Compile     : javac UncheckedExceptionsDemo.java
 * Run         : java UncheckedExceptionsDemo
 * Sample Output:
 * === Unchecked (Runtime) Exceptions Demo ===
 * 1. ArithmeticException caught            : / by zero
 * 2. NullPointerException caught           : Cannot invoke "String.toUpperCase()" because "name" is null
 * 3. ArrayIndexOutOfBoundsException caught : Index 3 out of bounds for length 3
 * 4. NumberFormatException caught          : For input string: "12a3"
 * Note: Unchecked exceptions extend RuntimeException and occur at runtime.
 */

public class UncheckedExceptionsDemo {

    public static void main(String[] args) {
        System.out.println("=== Unchecked (Runtime) Exceptions Demo ===");

        // 1. ArithmeticException
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("1. ArithmeticException caught            : " + e.getMessage());
        }

        // 2. NullPointerException
        try {
            String name = null;
            System.out.println(name.toUpperCase());
        } catch (NullPointerException e) {
            System.out.println("2. NullPointerException caught           : " + e.getMessage());
        }

        // 3. ArrayIndexOutOfBoundsException
        try {
            int[] scores = {85, 90, 95};
            System.out.println(scores[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("3. ArrayIndexOutOfBoundsException caught : " + e.getMessage());
        }

        // 4. NumberFormatException
        try {
            int value = Integer.parseInt("12a3");
            System.out.println(value);
        } catch (NumberFormatException e) {
            System.out.println("4. NumberFormatException caught          : " + e.getMessage());
        }

        System.out.println("Note: Unchecked exceptions extend RuntimeException and occur at runtime.");
    }
}
