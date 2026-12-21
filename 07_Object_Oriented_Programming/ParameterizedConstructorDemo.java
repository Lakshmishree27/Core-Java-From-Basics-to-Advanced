/*
 * Topic         : Object-Oriented Programming
 * Program       : ParameterizedConstructorDemo.java
 * Objective     : Demonstrate parameterized constructors to initialize different objects
 *                 with custom values at creation time.
 * Compile       : javac ParameterizedConstructorDemo.java
 * Run           : java ParameterizedConstructorDemo
 * Sample Output :
 * ID: 101 | Name: Priya | Salary: 65000.0
 * ID: 102 | Name: Rohan | Salary: 72000.0
 * Note: Total payroll = 137000.0
 */

class ParamEmployee {
    int id;
    String name;
    double salary;

    // Parameterized constructor receives initial data as arguments
    ParamEmployee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void printInfo() {
        System.out.println("ID: " + id + " | Name: " + name + " | Salary: " + salary);
    }
}

public class ParameterizedConstructorDemo {
    public static void main(String[] args) {
        ParamEmployee e1 = new ParamEmployee(101, "Priya", 65000.0);
        ParamEmployee e2 = new ParamEmployee(102, "Rohan", 72000.0);

        e1.printInfo();
        e2.printInfo();
        System.out.println("Note: Total payroll = " + (e1.salary + e2.salary));
    }
}
