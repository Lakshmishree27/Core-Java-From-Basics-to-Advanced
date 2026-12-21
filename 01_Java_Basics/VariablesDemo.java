/*
 * Topic         : 01_Java_Basics
 * Program       : VariablesDemo.java
 * Objective     : Demonstrate local, instance, and static variables in Java.
 * Compile       : javac VariablesDemo.java
 * Run           : java VariablesDemo
 * Sample Output :
 * Local Variable (methodCounter)   : 10
 * Static Variable (courseName)     : Core Java
 * Student 1 Instance Name          : Aarav
 * Student 1 Instance Age           : 20
 * Student 2 Instance Name          : Meera
 * Student 2 Instance Age           : 22
 * Shared Static Variable (updated) : Advanced Core Java
 */

public class VariablesDemo {

    // Static variable: shared across all objects of this class.
    static String courseName = "Core Java";

    // Instance variables: each object gets its own separate copy.
    String studentName;
    int studentAge;

    public static void main(String[] args) {
        // Local variable: declared inside a method; must be initialized before use.
        int methodCounter = 10;

        System.out.println("Local Variable (methodCounter)   : " + methodCounter);
        System.out.println("Static Variable (courseName)     : " + courseName);

        // Creating the first object and setting its instance variables.
        VariablesDemo student1 = new VariablesDemo();
        student1.studentName = "Aarav";
        student1.studentAge = 20;

        // Creating the second object with different instance values.
        VariablesDemo student2 = new VariablesDemo();
        student2.studentName = "Meera";
        student2.studentAge = 22;

        System.out.println("Student 1 Instance Name          : " + student1.studentName);
        System.out.println("Student 1 Instance Age           : " + student1.studentAge);
        System.out.println("Student 2 Instance Name          : " + student2.studentName);
        System.out.println("Student 2 Instance Age           : " + student2.studentAge);

        // Updating the static variable affects every reference to it.
        VariablesDemo.courseName = "Advanced Core Java";
        System.out.println("Shared Static Variable (updated) : " + courseName);
    }
}
