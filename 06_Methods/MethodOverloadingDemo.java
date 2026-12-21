/*
 * Topic         : Methods
 * Program       : MethodOverloadingDemo.java
 * Objective     : Demonstrate method overloading by varying parameter count,
 *                 parameter data types, and parameter order.
 * Compile       : javac MethodOverloadingDemo.java
 * Run           : java MethodOverloadingDemo
 * Sample Output :
 * add(int, int)         : 15
 * add(int, int, int)    : 30
 * add(double, double)   : 8.7
 * display(String, int)  : Name=Kiran, Age=22
 * display(int, String)  : ID=101, Label=Student
 */

public class MethodOverloadingDemo {

    // 1. Overloading by NUMBER of parameters
    public static int add(int a, int b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    // 2. Overloading by DATA TYPE of parameters
    public static double add(double a, double b) {
        return a + b;
    }

    // 3. Overloading by ORDER of parameters
    public static void display(String name, int age) {
        System.out.println("display(String, int)  : Name=" + name + ", Age=" + age);
    }

    public static void display(int id, String label) {
        System.out.println("display(int, String)  : ID=" + id + ", Label=" + label);
    }

    public static void main(String[] args) {
        System.out.println("add(int, int)         : " + add(7, 8));
        System.out.println("add(int, int, int)    : " + add(5, 10, 15));
        System.out.println("add(double, double)   : " + add(3.2, 5.5));

        display("Kiran", 22);
        display(101, "Student");
    }
}
