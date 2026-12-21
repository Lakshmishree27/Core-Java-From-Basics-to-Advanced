/*
 * Topic       : File Handling
 * Program     : SerializationDemo.java
 * Objective   : Demonstrate Java object serialization using ObjectOutputStream
 *               and Serializable, including a transient field that is NOT saved
 *               to the byte stream (useful for sensitive data like passwords).
 * Compile     : javac SerializationDemo.java
 * Run         : java SerializationDemo
 * Sample Output:
 * === Serialization Demo ===
 * Original object : SerializationStudent{id=101, name='Aarav', gpa=8.9, password='secretPassword123'}
 * Object serialized successfully to student_data.ser
 * Note: The 'transient' password field is skipped during serialization.
 */

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

// Unique helper class implementing Serializable marker interface
class SerializationStudent implements Serializable {
    // Recommended version identifier for serialization compatibility
    private static final long serialVersionUID = 1L;

    private final int id;
    private final String name;
    private final double gpa;

    // 'transient' prevents this field from being written during serialization
    private final transient String password;

    public SerializationStudent(int id, String name, double gpa, String password) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
        this.password = password;
    }

    @Override
    public String toString() {
        return "SerializationStudent{id=" + id + ", name='" + name + "', gpa=" + gpa
                + ", password='" + password + "'}";
    }
}

public class SerializationDemo {

    private static final String FILE_NAME = "student_data.ser";

    public static void main(String[] args) {
        System.out.println("=== Serialization Demo ===");

        SerializationStudent student = new SerializationStudent(101, "Aarav", 8.9, "secretPassword123");
        System.out.println("Original object : " + student);

        // ObjectOutputStream converts the object graph into bytes and writes to a file
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(student);
            System.out.println("Object serialized successfully to " + FILE_NAME);
            System.out.println("Note: The 'transient' password field is skipped during serialization.");
        } catch (IOException e) {
            System.out.println("Serialization error: " + e.getMessage());
        }
    }
}
