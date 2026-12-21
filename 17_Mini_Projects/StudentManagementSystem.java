/*
 * Topic      : Mini Projects
 * Program    : StudentManagementSystem.java
 * Objective  : Build a complete, menu-driven console application to manage student records
 *              (add, view all, search by ID, update marks, delete) using HashMap and input validation.
 * Compile    : javac StudentManagementSystem.java
 * Run        : java StudentManagementSystem
 * Sample Input:
 * 1
 * 101
 * Aarav
 * 88
 * 2
 * 3
 * 101
 * 4
 * 101
 * 94
 * 5
 * 101
 * 6
 * Sample Output:
 * === Student Management System ===
 *
 * --- Menu ---
 * 1. Add Student
 * 2. View All Students
 * 3. Search Student by ID
 * 4. Update Student Marks
 * 5. Delete Student
 * 6. Exit
 * Enter choice: 1
 * Enter Student ID: 101
 * Enter Name: Aarav
 * Enter Marks (0-100): 88
 * Student added successfully!
 *
 * --- Menu ---
 * ...
 * Enter choice: 2
 * ID    Name            Marks  Grade
 * -----------------------------------
 * 101   Aarav           88     B
 *
 * --- Menu ---
 * ...
 * Enter choice: 3
 * Enter Student ID to search: 101
 * Found -> ID: 101 | Name: Aarav | Marks: 88 | Grade: B
 *
 * --- Menu ---
 * ...
 * Enter choice: 4
 * Enter Student ID to update: 101
 * Enter new Marks (0-100): 94
 * Marks updated successfully!
 *
 * --- Menu ---
 * ...
 * Enter choice: 5
 * Enter Student ID to delete: 101
 * Student deleted successfully!
 *
 * --- Menu ---
 * ...
 * Enter choice: 6
 * Exiting Student Management System. Goodbye!
 */

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Unique helper model class for StudentManagementSystem
class SmsStudent {
    private final int id;
    private final String name;
    private int marks;

    public SmsStudent(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public String getGrade() {
        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 60) {
            return "C";
        } else if (marks >= 40) {
            return "D";
        }
        return "F";
    }
}

public class StudentManagementSystem {
    private static final Map<Integer, SmsStudent> students = new HashMap<Integer, SmsStudent>();

    // Helper to read a validated integer from Scanner
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid integer.");
            }
        }
    }

    private static int readMarks(Scanner scanner, String prompt) {
        while (true) {
            int marks = readInt(scanner, prompt);
            if (marks >= 0 && marks <= 100) {
                return marks;
            }
            System.out.println("Marks must be between 0 and 100.");
        }
    }

    private static void addStudent(Scanner scanner) {
        int id = readInt(scanner, "Enter Student ID: ");
        if (students.containsKey(id)) {
            System.out.println("A student with ID " + id + " already exists.");
            return;
        }
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        int marks = readMarks(scanner, "Enter Marks (0-100): ");
        students.put(id, new SmsStudent(id, name, marks));
        System.out.println("Student added successfully!");
    }

    private static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }
        System.out.printf("%-5s %-15s %-6s %s%n", "ID", "Name", "Marks", "Grade");
        System.out.println("-----------------------------------");
        for (SmsStudent s : students.values()) {
            System.out.printf("%-5d %-15s %-6d %s%n", s.getId(), s.getName(), s.getMarks(), s.getGrade());
        }
    }

    private static void searchStudent(Scanner scanner) {
        int id = readInt(scanner, "Enter Student ID to search: ");
        SmsStudent student = students.get(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Found -> ID: " + student.getId()
            + " | Name: " + student.getName()
            + " | Marks: " + student.getMarks()
            + " | Grade: " + student.getGrade());
    }

    private static void updateMarks(Scanner scanner) {
        int id = readInt(scanner, "Enter Student ID to update: ");
        SmsStudent student = students.get(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        int newMarks = readMarks(scanner, "Enter new Marks (0-100): ");
        student.setMarks(newMarks);
        System.out.println("Marks updated successfully!");
    }

    private static void deleteStudent(Scanner scanner) {
        int id = readInt(scanner, "Enter Student ID to delete: ");
        if (students.remove(id) != null) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Student Management System ===");

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("--- Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            int choice = readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1:
                    addStudent(scanner);
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent(scanner);
                    break;
                case 4:
                    updateMarks(scanner);
                    break;
                case 5:
                    deleteStudent(scanner);
                    break;
                case 6:
                    running = false;
                    System.out.println("Exiting Student Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 6.");
            }
        }
        scanner.close();
    }
}
