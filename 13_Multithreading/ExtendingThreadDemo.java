/*
 * Topic      : Multithreading
 * Program    : ExtendingThreadDemo.java
 * Objective  : Show how to create concurrent worker threads by extending java.lang.Thread
 *              and overriding the run() method.
 * Compile    : javac ExtendingThreadDemo.java
 * Run        : java ExtendingThreadDemo
 * Sample Output:
 * === Extending Thread Class Demo ===
 * Starting download threads...
 * File-A: step 1/3 completed
 * File-B: step 1/3 completed
 * File-A: step 2/3 completed
 * File-B: step 2/3 completed
 * File-A: step 3/3 completed
 * File-B: step 3/3 completed
 * File-A: finished!
 * File-B: finished!
 * Main thread completed.
 *
 * Note: Thread interleaving order may vary from run to run.
 */

// Custom thread class representing a simple file download task
class EtDownloadThread extends Thread {
    private final String fileName;
    private final int totalSteps;

    public EtDownloadThread(String fileName, int totalSteps) {
        super(fileName + "-Thread"); // Set a meaningful thread name
        this.fileName = fileName;
        this.totalSteps = totalSteps;
    }

    @Override
    public void run() {
        for (int step = 1; step <= totalSteps; step++) {
            System.out.println(fileName + ": step " + step + "/" + totalSteps + " completed");
            try {
                Thread.sleep(150); // Simulate work taking time
            } catch (InterruptedException e) {
                System.out.println(fileName + " was interrupted.");
                Thread.currentThread().interrupt(); // Restore interrupt flag
                return;
            }
        }
        System.out.println(fileName + ": finished!");
    }
}

public class ExtendingThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Extending Thread Class Demo ===");

        EtDownloadThread downloadA = new EtDownloadThread("File-A", 3);
        EtDownloadThread downloadB = new EtDownloadThread("File-B", 3);

        System.out.println("Starting download threads...");
        downloadA.start(); // Creates a new call stack and invokes run()
        downloadB.start();

        // Ensure main waits for both worker threads to complete
        downloadA.join();
        downloadB.join();

        System.out.println("Main thread completed.");
    }
}
