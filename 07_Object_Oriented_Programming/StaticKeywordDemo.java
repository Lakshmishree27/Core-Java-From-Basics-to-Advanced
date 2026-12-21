/*
 * Topic         : Object-Oriented Programming
 * Program       : StaticKeywordDemo.java
 * Objective     : Demonstrate static variables, static methods, static initializer blocks,
 *                 and static nested classes.
 * Compile       : javac StaticKeywordDemo.java
 * Run           : java StaticKeywordDemo
 * Sample Output :
 * Static block executed: Counter initialized to 0
 * Created: Alice (Total: 1)
 * Created: Bob (Total: 2)
 * Total instances via static method: 2
 * Static nested helper says: Config v1.0
 */

class StaticCounter {
    // Static variable is shared across ALL objects of the class
    private static int instanceCount;
    private String owner;

    // Static block runs ONCE when the class is first loaded into memory
    static {
        instanceCount = 0;
        System.out.println("Static block executed: Counter initialized to " + instanceCount);
    }

    StaticCounter(String owner) {
        this.owner = owner;
        instanceCount++;
        System.out.println("Created: " + this.owner + " (Total: " + instanceCount + ")");
    }

    // Static method can only directly access static members
    static int getInstanceCount() {
        return instanceCount;
    }

    // Static nested class does not require an outer class instance
    static class StaticConfigInfo {
        static String getVersion() {
            return "Config v1.0";
        }
    }
}

public class StaticKeywordDemo {
    public static void main(String[] args) {
        new StaticCounter("Alice");
        new StaticCounter("Bob");

        System.out.println("Total instances via static method: " + StaticCounter.getInstanceCount());
        System.out.println("Static nested helper says: " + StaticCounter.StaticConfigInfo.getVersion());
    }
}
