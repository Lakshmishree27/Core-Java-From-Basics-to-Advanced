/*
 * Topic      : Advanced Java Concepts
 * Program    : NestedClassesDemo.java
 * Objective  : Compare static nested classes (independent of an outer instance) with
 *              non-static inner classes (tied to a specific outer instance).
 * Compile    : javac NestedClassesDemo.java
 * Run        : java NestedClassesDemo
 * Sample Output:
 * === Static Nested vs Non-Static Inner Class ===
 * [Static Nested] App Name: CoreJavaApp (no outer instance needed)
 * [Non-Static Inner] User: Elena inside CoreJavaApp
 */

class NcOuterApp {
    private static final String APP_NAME = "CoreJavaApp";
    private final String currentUser;

    public NcOuterApp(String currentUser) {
        this.currentUser = currentUser;
    }

    // Static nested class: can access ONLY static members of NcOuterApp
    static class Config {
        public void displayAppName() {
            System.out.println("[Static Nested] App Name: " + APP_NAME + " (no outer instance needed)");
        }
    }

    // Non-static inner class: can access BOTH static and instance members of NcOuterApp
    class Session {
        public void displaySession() {
            System.out.println("[Non-Static Inner] User: " + currentUser + " inside " + APP_NAME);
        }
    }
}

public class NestedClassesDemo {
    public static void main(String[] args) {
        System.out.println("=== Static Nested vs Non-Static Inner Class ===");

        // Instantiated directly WITHOUT creating NcOuterApp
        NcOuterApp.Config config = new NcOuterApp.Config();
        config.displayAppName();

        // Requires an existing NcOuterApp instance
        NcOuterApp app = new NcOuterApp("Elena");
        NcOuterApp.Session session = app.new Session();
        session.displaySession();
    }
}
