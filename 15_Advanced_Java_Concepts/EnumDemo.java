/*
 * Topic      : Advanced Java Concepts
 * Program    : EnumDemo.java
 * Objective  : Demonstrate Java enums with fields, constructors, methods,
 *              values(), ordinal(), and valueOf().
 * Compile    : javac EnumDemo.java
 * Run        : java EnumDemo
 * Sample Output:
 * === Java Enum Demo ===
 * All Order Statuses:
 *   0: PENDING   - Waiting for payment (Final: false)
 *   1: SHIPPED   - On the way (Final: false)
 *   2: DELIVERED - Received by customer (Final: true)
 *   3: CANCELLED - Order cancelled (Final: true)
 * Lookup via valueOf('SHIPPED'): SHIPPED - On the way
 * Is DELIVERED final?          : true
 */

// Enum with fields, constructor, and instance methods
enum EdOrderStatus {
    PENDING("Waiting for payment", false),
    SHIPPED("On the way", false),
    DELIVERED("Received by customer", true),
    CANCELLED("Order cancelled", true);

    private final String description;
    private final boolean finalState;

    // Enum constructors are implicitly private
    EdOrderStatus(String description, boolean finalState) {
        this.description = description;
        this.finalState = finalState;
    }

    public String getDescription() {
        return description;
    }

    public boolean isFinalState() {
        return finalState;
    }
}

public class EnumDemo {
    public static void main(String[] args) {
        System.out.println("=== Java Enum Demo ===");

        // Iterate over all enum constants using values()
        System.out.println("All Order Statuses:");
        for (EdOrderStatus status : EdOrderStatus.values()) {
            System.out.printf("  %d: %-9s - %s (Final: %b)%n",
                status.ordinal(), status.name(), status.getDescription(), status.isFinalState());
        }

        // Convert a String into an enum constant using valueOf()
        EdOrderStatus lookedUp = EdOrderStatus.valueOf("SHIPPED");
        System.out.println("Lookup via valueOf('SHIPPED'): " + lookedUp.name() + " - " + lookedUp.getDescription());
        System.out.println("Is DELIVERED final?          : " + EdOrderStatus.DELIVERED.isFinalState());
    }
}
