/*
 * Topic      : Multithreading
 * Program    : ThreadPriorityDemo.java
 * Objective  : Demonstrate Java thread priority constants (MIN_PRIORITY, NORM_PRIORITY,
 *              MAX_PRIORITY) and explain that priorities are hints to the scheduler.
 * Compile    : javac ThreadPriorityDemo.java
 * Run        : java ThreadPriorityDemo
 * Sample Output:
 * === Thread Priority Demo ===
 * MIN_PRIORITY  = 1
 * NORM_PRIORITY = 5
 * MAX_PRIORITY  = 10
 * Main thread default priority: 5
 * [LowPriority] Priority: 1
 * [NormalPriority] Priority: 5
 * [HighPriority] Priority: 10
 * Note: Priority is only a hint to the OS/JVM scheduler, not a strict execution guarantee.
 */

class TpPriorityWorker implements Runnable {
    @Override
    public void run() {
        Thread current = Thread.currentThread();
        System.out.println("[" + current.getName() + "] Priority: " + current.getPriority());
    }
}

public class ThreadPriorityDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Thread Priority Demo ===");
        System.out.println("MIN_PRIORITY  = " + Thread.MIN_PRIORITY);
        System.out.println("NORM_PRIORITY = " + Thread.NORM_PRIORITY);
        System.out.println("MAX_PRIORITY  = " + Thread.MAX_PRIORITY);
        System.out.println("Main thread default priority: " + Thread.currentThread().getPriority());

        Thread low = new Thread(new TpPriorityWorker(), "LowPriority");
        Thread normal = new Thread(new TpPriorityWorker(), "NormalPriority");
        Thread high = new Thread(new TpPriorityWorker(), "HighPriority");

        // Assign priorities (must be between 1 and 10 inclusive)
        low.setPriority(Thread.MIN_PRIORITY);
        normal.setPriority(Thread.NORM_PRIORITY);
        high.setPriority(Thread.MAX_PRIORITY);

        low.start();
        normal.start();
        high.start();

        low.join();
        normal.join();
        high.join();

        System.out.println("Note: Priority is only a hint to the OS/JVM scheduler, not a strict execution guarantee.");
    }
}
