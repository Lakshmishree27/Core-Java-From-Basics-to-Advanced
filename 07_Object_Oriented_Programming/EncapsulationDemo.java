/*
 * Topic         : Object-Oriented Programming
 * Program       : EncapsulationDemo.java
 * Objective     : Demonstrate encapsulation using private fields and public
 *                 getters/setters with validation rules to protect object state.
 * Compile       : javac EncapsulationDemo.java
 * Run           : java EncapsulationDemo
 * Sample Output :
 * Invalid age ignored (must be 5..100): 2
 * Invalid GPA ignored (must be 0.0..4.0): 4.8
 * Student: Kavya | Age: 20 | GPA: 3.75
 */

class EncapStudent {
    // Private fields cannot be accessed directly from outside this class
    private String name;
    private int age;
    private double gpa;

    EncapStudent(String name, int age, double gpa) {
        this.name = name;
        setAge(age);
        setGpa(gpa);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 5 && age <= 100) {
            this.age = age;
        } else {
            System.out.println("Invalid age ignored (must be 5..100): " + age);
        }
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Invalid GPA ignored (must be 0.0..4.0): " + gpa);
        }
    }
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        EncapStudent student = new EncapStudent("Kavya", 20, 3.75);

        // Validation inside setters prevents invalid data from corrupting state
        student.setAge(2);
        student.setGpa(4.8);

        System.out.println("Student: " + student.getName()
                + " | Age: " + student.getAge()
                + " | GPA: " + student.getGpa());
    }
}
