/*
 * Topic         : Object-Oriented Programming
 * Program       : AggregationDemo.java
 * Objective     : Demonstrate Aggregation (weak HAS-A relationship) where a Department
 *                 holds references to Professors created outside it; both can exist independently.
 * Compile       : javac AggregationDemo.java
 * Run           : java AggregationDemo
 * Sample Output :
 * Department: Computer Science
 * - Prof. Nair (Algorithms)
 * - Prof. Mehta (Databases)
 *
 * After clearing department reference, professor still exists:
 * Prof. Nair (Algorithms)
 */

import java.util.ArrayList;
import java.util.List;

class AggProfessor {
    private String name;
    private String specialty;

    AggProfessor(String name, String specialty) {
        this.name = name;
        this.specialty = specialty;
    }

    String getDetails() {
        return name + " (" + specialty + ")";
    }
}

class AggDepartment {
    private String deptName;
    // Weak HAS-A: stores references to AggProfessor objects created externally
    private List<AggProfessor> professors = new ArrayList<AggProfessor>();

    AggDepartment(String deptName) {
        this.deptName = deptName;
    }

    void addProfessor(AggProfessor professor) {
        professors.add(professor);
    }

    void showDepartment() {
        System.out.println("Department: " + deptName);
        for (AggProfessor professor : professors) {
            System.out.println("- " + professor.getDetails());
        }
    }
}

public class AggregationDemo {
    public static void main(String[] args) {
        // Professors are created independently outside the department
        AggProfessor prof1 = new AggProfessor("Prof. Nair", "Algorithms");
        AggProfessor prof2 = new AggProfessor("Prof. Mehta", "Databases");

        AggDepartment csDept = new AggDepartment("Computer Science");
        csDept.addProfessor(prof1);
        csDept.addProfessor(prof2);
        csDept.showDepartment();

        // Removing the department does NOT destroy the Professor objects
        csDept = null;
        System.out.println("\nAfter clearing department reference, professor still exists:");
        System.out.println(prof1.getDetails());
    }
}
