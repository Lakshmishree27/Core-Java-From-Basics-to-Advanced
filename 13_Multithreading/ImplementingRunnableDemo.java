/*
 * Topic      : Multithreading
 * Program    : ImplementingRunnableDemo.java
 * Objective  : Demonstrate implementing the Runnable interface to separate task logic
 *              from thread management, allowing multiple threads to share or run tasks.
 * Compile    : javac ImplementingRunnableDemo.java
 * Run        : java ImplementingRunnableDemo
 * Sample Output:
 * === Implementing Runnable Interface Demo ===
 * [EmailWorker] Sending batch 1
 * [SmsWorker] Sending batch 1
 * [EmailWorker] Sending batch 2
 * [SmsWorker] Sending batch 2
 * [EmailWorker] Sending batch 3
 * [SmsWorker] Sending batch 3
 * [SharedTask] Executed by: Thread-One
 * [SharedTask] Executed by: Thread-Two
 * All notification tasks finished.
 *
 * Note: Exact interleaving order may vary between runs.
 */

// Runnable separates "what to do" from "how to execute it"
class IrNotificationTask implements Runnable {
    private final String label;
    private final int batches;

    public IrNotificationTask(String label, int batches) {
        this.label = label;
        this.batches = batches;
    }

    @Override
    public void run() {
        for (int i = 1; i <= batches; i++) {
            System.out.println("[" + label + "] Sending batch " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("[" + label + "] Task interrupted.");
                return;
            }
        }
    }
}

public class ImplementingRunnableDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Implementing Runnable Interface Demo ===");

        // Separate Runnable task instances passed to Thread objects
        Thread emailThread = new Thread(new IrNotificationTask("EmailWorker", 3));
        Thread smsThread = new Thread(new IrNotificationTask("SmsWorker", 3));

        emailThread.start();
        smsThread.start();
        emailThread.join();
        smsThread.join();

        // A single Runnable instance can also be shared by multiple threads
        Runnable sharedTask = new Runnable() {
            @Override
            public void run() {
                System.out.println("[SharedTask] Executed by: " + Thread.currentThread().getName());
            }
        };

        Thread t1 = new Thread(sharedTask, "Thread-One");
        Thread t2 = new Thread(sharedTask, "Thread-Two");
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("All notification tasks finished.");
    }
}
