/*
 * Topic         : Object-Oriented Programming
 * Program       : SuperKeywordDemo.java
 * Objective     : Demonstrate using 'super' to invoke parent constructor super(),
 *                 access a hidden parent field, and call an overridden parent method.
 * Compile       : javac SuperKeywordDemo.java
 * Run           : java SuperKeywordDemo
 * Sample Output :
 * Parent constructor: Person initialized
 * Child constructor: Student initialized
 * Parent role : Person
 * Child role  : Student
 * Person greeting: Hello, I am Ananya.
 * Student extension: I study Computer Science.
 */

class SuperPerson {
    String role = "Person";
    String name;

    SuperPerson(String name) {
        this.name = name;
        System.out.println("Parent constructor: Person initialized");
    }

    void greet() {
        System.out.println("Person greeting: Hello, I am " + name + ".");
    }
}

class SuperStudent extends SuperPerson {
    // Shadows parent's 'role' field
    String role = "Student";
    String major;

    SuperStudent(String name, String major) {
        // super() must be the first statement in the subclass constructor
        super(name);
        this.major = major;
        System.out.println("Child constructor: Student initialized");
    }

    void showRoles() {
        System.out.println("Parent role : " + super.role);
        System.out.println("Child role  : " + this.role);
    }

    @Override
    void greet() {
        super.greet(); // Call parent's version first
        System.out.println("Student extension: I study " + major + ".");
    }
}

public class SuperKeywordDemo {
    public static void main(String[] args) {
        SuperStudent student = new SuperStudent("Ananya", "Computer Science");
        student.showRoles();
        student.greet();
    }
}
