/*
 * Topic         : Object-Oriented Programming
 * Program       : CompileTimePolymorphismDemo.java
 * Objective     : Demonstrate compile-time polymorphism (static binding) where the
 *                 compiler selects the matching overloaded method based on argument types.
 * Compile       : javac CompileTimePolymorphismDemo.java
 * Run           : java CompileTimePolymorphismDemo
 * Sample Output :
 * Printing integer : 42
 * Printing double  : 3.14159
 * Printing text    : Core Java
 * Printing pair    : Score = 98
 */

class CompileTimePrinter {
    void print(int number) {
        System.out.println("Printing integer : " + number);
    }

    void print(double decimal) {
        System.out.println("Printing double  : " + decimal);
    }

    void print(String text) {
        System.out.println("Printing text    : " + text);
    }

    void print(String label, int value) {
        System.out.println("Printing pair    : " + label + " = " + value);
    }
}

public class CompileTimePolymorphismDemo {
    public static void main(String[] args) {
        CompileTimePrinter printer = new CompileTimePrinter();

        // The compiler resolves which method to call at compile time
        printer.print(42);
        printer.print(3.14159);
        printer.print("Core Java");
        printer.print("Score", 98);
    }
}
