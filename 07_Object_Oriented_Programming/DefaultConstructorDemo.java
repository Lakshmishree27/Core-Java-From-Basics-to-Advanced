/*
 * Topic         : Object-Oriented Programming
 * Program       : DefaultConstructorDemo.java
 * Objective     : Demonstrate the difference between Java's compiler-provided default
 *                 field values and an explicit no-argument constructor.
 * Compile       : javac DefaultConstructorDemo.java
 * Run           : java DefaultConstructorDemo
 * Sample Output :
 * Compiler-supplied default constructor values:
 * Name: null | RollNo: 0 | Active: false
 *
 * Explicit no-arg constructor values:
 * Name: Unassigned | RollNo: -1 | Active: true
 */

// No constructor defined here: Java automatically supplies a default no-arg constructor
class CompilerDefaultStudent {
    String name;    // defaults to null
    int rollNo;     // defaults to 0
    boolean active; // defaults to false

    void print() {
        System.out.println("Name: " + name + " | RollNo: " + rollNo + " | Active: " + active);
    }
}

// Explicit no-arg constructor sets meaningful initial values
class ExplicitNoArgStudent {
    String name;
    int rollNo;
    boolean active;

    ExplicitNoArgStudent() {
        name = "Unassigned";
        rollNo = -1;
        active = true;
    }

    void print() {
        System.out.println("Name: " + name + " | RollNo: " + rollNo + " | Active: " + active);
    }
}

public class DefaultConstructorDemo {
    public static void main(String[] args) {
        System.out.println("Compiler-supplied default constructor values:");
        CompilerDefaultStudent s1 = new CompilerDefaultStudent();
        s1.print();

        System.out.println("\nExplicit no-arg constructor values:");
        ExplicitNoArgStudent s2 = new ExplicitNoArgStudent();
        s2.print();
    }
}
