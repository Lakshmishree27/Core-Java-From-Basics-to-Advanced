/*
 * Topic       : Collections Framework
 * Program     : ComparableDemo.java
 * Objective   : Demonstrate natural ordering of custom objects by implementing
 *               Comparable<ComparableStudent> and sorting with Collections.sort().
 * Compile     : javac ComparableDemo.java
 * Run         : java ComparableDemo
 * Sample Output:
 * === Comparable Demo (Natural Sorting by Marks) ===
 * Before sorting:
 *   Student{id=103, name='Riya', marks=82}
 *   Student{id=101, name='Arjun', marks=94}
 *   Student{id=104, name='Neha', marks=76}
 *   Student{id=102, name='Kabir', marks=88}
 * After sorting (ascending marks):
 *   Student{id=104, name='Neha', marks=76}
 *   Student{id=103, name='Riya', marks=82}
 *   Student{id=102, name='Kabir', marks=88}
 *   Student{id=101, name='Arjun', marks=94}
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Unique helper class implementing Comparable for natural ordering by marks
class ComparableStudent implements Comparable<ComparableStudent> {
    private final int id;
    private final String name;
    private final int marks;

    public ComparableStudent(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Defines natural ascending order by marks
    @Override
    public int compareTo(ComparableStudent other) {
        return Integer.compare(this.marks, other.marks);
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', marks=" + marks + "}";
    }
}

public class ComparableDemo {

    public static void main(String[] args) {
        System.out.println("=== Comparable Demo (Natural Sorting by Marks) ===");

        List<ComparableStudent> students = new ArrayList<>();
        students.add(new ComparableStudent(103, "Riya", 82));
        students.add(new ComparableStudent(101, "Arjun", 94));
        students.add(new ComparableStudent(104, "Neha", 76));
        students.add(new ComparableStudent(102, "Kabir", 88));

        System.out.println("Before sorting:");
        for (ComparableStudent s : students) {
            System.out.println("  " + s);
        }

        // Uses Comparable.compareTo() defined inside ComparableStudent
        Collections.sort(students);

        System.out.println("After sorting (ascending marks):");
        for (ComparableStudent s : students) {
            System.out.println("  " + s);
        }
    }
}
