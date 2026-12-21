/*
 * Topic      : Mini Projects
 * Program    : EmployeeManagementSystem.java
 * Objective  : Build a menu-driven console app to manage employee records (add, view all,
 *              search by ID, update salary, delete) using HashMap and input validation.
 * Compile    : javac EmployeeManagementSystem.java
 * Run        : java EmployeeManagementSystem
 * Sample Input:
 * 1
 * 501
 * Kabir Verma
 * Engineering
 * 75000
 * 2
 * 3
 * 501
 * 4
 * 501
 * 82000
 * 5
 * 501
 * 6
 * Sample Output:
 * === Employee Management System ===
 *
 * --- Menu ---
 * 1. Add Employee
 * 2. View All Employees
 * 3. Search Employee by ID
 * 4. Update Employee Salary
 * 5. Delete Employee
 * 6. Exit
 * Enter choice: 1
 * Enter Employee ID: 501
 * Enter Name: Kabir Verma
 * Enter Department: Engineering
 * Enter Salary: 75000
 * Employee added successfully!
 *
 * ...
 * Enter choice: 2
 * ID    Name            Department      Salary
 * --------------------------------------------------
 * 501   Kabir Verma     Engineering     $75000.00
 *
 * ...
 * Enter choice: 3
 * Enter Employee ID to search: 501
 * Found -> ID: 501 | Name: Kabir Verma | Dept: Engineering | Salary: $75000.00
 *
 * ...
 * Enter choice: 4
 * Enter Employee ID to update salary: 501
 * Enter New Salary: 82000
 * Salary updated successfully!
 *
 * ...
 * Enter choice: 5
 * Enter Employee ID to delete: 501
 * Employee deleted successfully!
 *
 * ...
 * Enter choice: 6
 * Exiting Employee Management System. Goodbye!
 */

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Unique helper model class for EmployeeManagementSystem
class EmsEmployee {
    private final int id;
    private final String name;
    private final String department;
    private double salary;

    public EmsEmployee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

public class EmployeeManagementSystem {
    private static final Map<Integer, EmsEmployee> employees = new HashMap<Integer, EmsEmployee>();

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

    private static double readPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value > 0) {
                    return value;
                }
                System.out.println("Value must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private static String readNonEmptyText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    private static void addEmployee(Scanner scanner) {
        int id = readInt(scanner, "Enter Employee ID: ");
        if (employees.containsKey(id)) {
            System.out.println("Employee ID " + id + " already exists.");
            return;
        }
        String name = readNonEmptyText(scanner, "Enter Name: ");
        String dept = readNonEmptyText(scanner, "Enter Department: ");
        double salary = readPositiveDouble(scanner, "Enter Salary: ");
        employees.put(id, new EmsEmployee(id, name, dept, salary));
        System.out.println("Employee added successfully!");
    }

    private static void viewAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }
        System.out.printf("%-5s %-15s %-15s %s%n", "ID", "Name", "Department", "Salary");
        System.out.println("--------------------------------------------------");
        for (EmsEmployee emp : employees.values()) {
            System.out.printf("%-5d %-15s %-15s $%.2f%n",
                emp.getId(), emp.getName(), emp.getDepartment(), emp.getSalary());
        }
    }

    private static void searchEmployee(Scanner scanner) {
        int id = readInt(scanner, "Enter Employee ID to search: ");
        EmsEmployee emp = employees.get(id);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }
        System.out.printf("Found -> ID: %d | Name: %s | Dept: %s | Salary: $%.2f%n",
            emp.getId(), emp.getName(), emp.getDepartment(), emp.getSalary());
    }

    private static void updateSalary(Scanner scanner) {
        int id = readInt(scanner, "Enter Employee ID to update salary: ");
        EmsEmployee emp = employees.get(id);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }
        double newSalary = readPositiveDouble(scanner, "Enter New Salary: ");
        emp.setSalary(newSalary);
        System.out.println("Salary updated successfully!");
    }

    private static void deleteEmployee(Scanner scanner) {
        int id = readInt(scanner, "Enter Employee ID to delete: ");
        if (employees.remove(id) != null) {
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Employee Management System ===");

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("--- Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            int choice = readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1:
                    addEmployee(scanner);
                    break;
                case 2:
                    viewAllEmployees();
                    break;
                case 3:
                    searchEmployee(scanner);
                    break;
                case 4:
                    updateSalary(scanner);
                    break;
                case 5:
                    deleteEmployee(scanner);
                    break;
                case 6:
                    running = false;
                    System.out.println("Exiting Employee Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 6.");
            }
        }
        scanner.close();
    }
}
