/*
 * Topic         : Object-Oriented Programming
 * Program       : AssociationDemo.java
 * Objective     : Demonstrate Association (USES-A relationship) where two independent
 *                 classes interact without one owning the other (Teacher teaches Student).
 * Compile       : javac AssociationDemo.java
 * Run           : java AssociationDemo
 * Sample Output :
 * Teacher Ms. Sharma teaches Student Aarav (Java Basics).
 * Teacher Ms. Sharma teaches Student Diya (OOP Concepts).
 * Independent check -> Student still exists: Aarav
 */

class AssocStudent {
    private String name;

    AssocStudent(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

class AssocTeacher {
    private String name;

    AssocTeacher(String name) {
        this.name = name;
    }

    // USES-A relationship: Teacher receives a Student reference temporarily to interact
    void teach(AssocStudent student, String topic) {
        System.out.println("Teacher " + name + " teaches Student "
                + student.getName() + " (" + topic + ").");
    }
}

public class AssociationDemo {
    public static void main(String[] args) {
        // Both Teacher and Student are created and live independently
        AssocTeacher teacher = new AssocTeacher("Ms. Sharma");
        AssocStudent student1 = new AssocStudent("Aarav");
        AssocStudent student2 = new AssocStudent("Diya");

        teacher.teach(student1, "Java Basics");
        teacher.teach(student2, "OOP Concepts");

        System.out.println("Independent check -> Student still exists: " + student1.getName());
    }
}
