/*
 * Topic         : Methods
 * Program       : StaticMethodsDemo.java
 * Objective     : Demonstrate static methods, utility methods, and how they are invoked
 *                 using the class name without creating an object.
 * Compile       : javac StaticMethodsDemo.java
 * Run           : java StaticMethodsDemo
 * Sample Output :
 * 25.0 C in Fahrenheit : 77.0 F
 * 77.0 F in Celsius    : 25.0 C
 * Max of 18 and 42     : 42
 * Is 17 prime?         : true
 */

class StaticMathHelper {
    // Static methods belong to the class, not to any individual instance
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    public static int max(int a, int b) {
        return (a >= b) ? a : b;
    }

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}

public class StaticMethodsDemo {
    public static void main(String[] args) {
        // Call static methods directly via ClassName.methodName()
        double f = StaticMathHelper.celsiusToFahrenheit(25.0);
        double c = StaticMathHelper.fahrenheitToCelsius(77.0);

        System.out.println("25.0 C in Fahrenheit : " + f + " F");
        System.out.println("77.0 F in Celsius    : " + c + " C");
        System.out.println("Max of 18 and 42     : " + StaticMathHelper.max(18, 42));
        System.out.println("Is 17 prime?         : " + StaticMathHelper.isPrime(17));
    }
}
