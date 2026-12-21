/*
 * Topic      : Advanced Java Concepts
 * Program    : GarbageCollectionDemo.java
 * Objective  : Illustrate objects becoming eligible for garbage collection (nullifying,
 *              reassigning, island of isolation), calling System.gc(), and reading
 *              JVM memory metrics via Runtime.
 * Compile    : javac GarbageCollectionDemo.java
 * Run        : java GarbageCollectionDemo
 * Sample Output:
 * === Garbage Collection & Runtime Memory Demo ===
 * Created temporary objects and made them eligible for GC:
 *   1. Nullified reference
 *   2. Reassigned reference
 *   3. Anonymous object without reference
 * Used memory before GC request : 4 MB
 * Requesting GC via System.gc() (JVM decides when to run)...
 * Used memory after GC request  : 1 MB
 * Total heap / Free heap        : 128 MB / 127 MB
 *
 * Note: Exact memory figures vary by JVM and platform.
 */

class GcSampleObject {
    private final String label;
    private final byte[] payload = new byte[1024 * 1024]; // 1 MB array to make memory visible

    public GcSampleObject(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public int getPayloadSize() {
        return payload.length;
    }
}

public class GarbageCollectionDemo {
    private static long bytesToMb(long bytes) {
        return bytes / (1024 * 1024);
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Garbage Collection & Runtime Memory Demo ===");
        Runtime runtime = Runtime.getRuntime();

        System.out.println("Created temporary objects and made them eligible for GC:");

        // 1. Nullifying a reference
        GcSampleObject obj1 = new GcSampleObject("Obj1");
        obj1 = null;
        System.out.println("  1. Nullified reference");

        // 2. Reassigning a reference to a different object
        GcSampleObject obj2 = new GcSampleObject("Obj2");
        obj2 = new GcSampleObject("Obj3");
        System.out.println("  2. Reassigned reference");

        // 3. Creating an object with no reference assigned
        new GcSampleObject("Anonymous");
        System.out.println("  3. Anonymous object without reference");

        long usedBefore = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Used memory before GC request : " + bytesToMb(usedBefore) + " MB");

        // Suggest (never force) that the JVM run garbage collection
        System.out.println("Requesting GC via System.gc() (JVM decides when to run)...");
        System.gc();
        Thread.sleep(200);

        long usedAfter = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Used memory after GC request  : " + bytesToMb(usedAfter) + " MB");
        System.out.println("Total heap / Free heap        : "
            + bytesToMb(runtime.totalMemory()) + " MB / "
            + bytesToMb(runtime.freeMemory()) + " MB");
        System.out.println("Active reference retained     : " + obj2.getLabel());
    }
}
