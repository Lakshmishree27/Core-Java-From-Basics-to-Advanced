/*
 * Topic      : Mini Projects
 * Program    : SimpleCalculator.java
 * Objective  : Build a menu-driven console calculator supporting add, subtract, multiply,
 *              divide, modulus, power, square root, and calculation history.
 * Compile    : javac SimpleCalculator.java
 * Run        : java SimpleCalculator
 * Sample Input:
 * 1
 * 12
 * 8
 * 6
 * 2
 * 5
 * 7
 * 81
 * 8
 * 9
 * Sample Output:
 * === Simple Console Calculator ===
 *
 * --- Menu ---
 * 1. Add
 * 2. Subtract
 * 3. Multiply
 * 4. Divide
 * 5. Modulus
 * 6. Power (a ^ b)
 * 7. Square Root
 * 8. View History
 * 9. Exit
 * Enter choice: 1
 * Enter first number: 12
 * Enter second number: 8
 * Result: 12.00 + 8.00 = 20.00
 *
 * ...
 * Enter choice: 6
 * Enter base: 2
 * Enter exponent: 5
 * Result: 2.00 ^ 5.00 = 32.00
 *
 * ...
 * Enter choice: 7
 * Enter number: 81
 * Result: sqrt(81.00) = 9.00
 *
 * ...
 * Enter choice: 8
 * --- Calculation History ---
 *   1. 12.00 + 8.00 = 20.00
 *   2. 2.00 ^ 5.00 = 32.00
 *   3. sqrt(81.00) = 9.00
 *
 * ...
 * Enter choice: 9
 * Exiting Simple Calculator. Goodbye!
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Unique helper class storing calculation history entries
class ScHistoryLog {
    private final List<String> entries = new ArrayList<String>();

    public void record(String entry) {
        entries.add(entry);
    }

    public void printAll() {
        if (entries.isEmpty()) {
            System.out.println("No calculations performed yet.");
            return;
        }
        System.out.println("--- Calculation History ---");
        for (int i = 0; i < entries.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + entries.get(i));
        }
    }
}

public class SimpleCalculator {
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

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid decimal value.");
            }
        }
    }

    private static void saveAndShow(ScHistoryLog history, String expression) {
        history.record(expression);
        System.out.println("Result: " + expression);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ScHistoryLog history = new ScHistoryLog();
        System.out.println("=== Simple Console Calculator ===");

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("--- Menu ---");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Modulus");
            System.out.println("6. Power (a ^ b)");
            System.out.println("7. Square Root");
            System.out.println("8. View History");
            System.out.println("9. Exit");

            int choice = readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1: {
                    double a = readDouble(scanner, "Enter first number: ");
                    double b = readDouble(scanner, "Enter second number: ");
                    saveAndShow(history, String.format("%.2f + %.2f = %.2f", a, b, a + b));
                    break;
                }
                case 2: {
                    double a = readDouble(scanner, "Enter first number: ");
                    double b = readDouble(scanner, "Enter second number: ");
                    saveAndShow(history, String.format("%.2f - %.2f = %.2f", a, b, a - b));
                    break;
                }
                case 3: {
                    double a = readDouble(scanner, "Enter first number: ");
                    double b = readDouble(scanner, "Enter second number: ");
                    saveAndShow(history, String.format("%.2f * %.2f = %.2f", a, b, a * b));
                    break;
                }
                case 4: {
                    double a = readDouble(scanner, "Enter dividend: ");
                    double b = readDouble(scanner, "Enter divisor: ");
                    if (b == 0) {
                        System.out.println("Error: Division by zero is not allowed.");
                    } else {
                        saveAndShow(history, String.format("%.2f / %.2f = %.2f", a, b, a / b));
                    }
                    break;
                }
                case 5: {
                    double a = readDouble(scanner, "Enter first number: ");
                    double b = readDouble(scanner, "Enter second number: ");
                    if (b == 0) {
                        System.out.println("Error: Modulus by zero is not allowed.");
                    } else {
                        saveAndShow(history, String.format("%.2f %% %.2f = %.2f", a, b, a % b));
                    }
                    break;
                }
                case 6: {
                    double base = readDouble(scanner, "Enter base: ");
                    double exponent = readDouble(scanner, "Enter exponent: ");
                    saveAndShow(history, String.format("%.2f ^ %.2f = %.2f",
                        base, exponent, Math.pow(base, exponent)));
                    break;
                }
                case 7: {
                    double num = readDouble(scanner, "Enter number: ");
                    if (num < 0) {
                        System.out.println("Error: Cannot calculate square root of a negative number.");
                    } else {
                        saveAndShow(history, String.format("sqrt(%.2f) = %.2f", num, Math.sqrt(num)));
                    }
                    break;
                }
                case 8:
                    history.printAll();
                    break;
                case 9:
                    running = false;
                    System.out.println("Exiting Simple Calculator. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 9.");
            }
        }
        scanner.close();
    }
}
