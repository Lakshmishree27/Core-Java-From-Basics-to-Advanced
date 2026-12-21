/*
 * Topic       : File Handling
 * Program     : DeserializationDemo.java
 * Objective   : Demonstrate Java object deserialization using ObjectInputStream.
 *               Automatically creates a sample .ser file if missing so the
 *               program runs standalone without throwing FileNotFoundException,
 *               and shows that a transient field restores as null.
 * Compile     : javac DeserializationDemo.java
 * Run         : java DeserializationDemo
 * Sample Output:
 * === Deserialization Demo ===
 * Sample file not found. Creating sample_profile.ser automatically...
 * Sample object saved with transient token='TEMP-TOKEN-999'.
 * Deserialized object : DeserializationProfile{id=202, username='meera_dev', active=true, sessionToken='null'}
 * Note: Transient fields are not persisted and restore to default values (null).
 */

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

// Unique Serializable class for this standalone deserialization demo
class DeserializationProfile implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final String username;
    private final boolean active;

    // Transient field will NOT be serialized; restores as null after deserialization
    private final transient String sessionToken;

    public DeserializationProfile(int id, String username, boolean active, String sessionToken) {
        this.id = id;
        this.username = username;
        this.active = active;
        this.sessionToken = sessionToken;
    }

    @Override
    public String toString() {
        return "DeserializationProfile{id=" + id + ", username='" + username
                + "', active=" + active + ", sessionToken='" + sessionToken + "'}";
    }
}

public class DeserializationDemo {

    private static final String FILE_NAME = "sample_profile.ser";

    // Create sample .ser file if missing so this program runs standalone
    private static void ensureSerializedFileExists() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("Sample file not found. Creating " + FILE_NAME + " automatically...");
            DeserializationProfile sample = new DeserializationProfile(202, "meera_dev", true, "TEMP-TOKEN-999");
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                oos.writeObject(sample);
            }
            System.out.println("Sample object saved with transient token='TEMP-TOKEN-999'.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Deserialization Demo ===");

        try {
            ensureSerializedFileExists();

            // ObjectInputStream reconstructs the object from the byte stream
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
                DeserializationProfile restored = (DeserializationProfile) ois.readObject();
                System.out.println("Deserialized object : " + restored);
                System.out.println("Note: Transient fields are not persisted and restore to default values (null).");
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Deserialization error: " + e.getMessage());
        }
    }
}
