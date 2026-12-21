/*
 * Topic      : Multithreading
 * Program    : ThreadLifeCycleDemo.java
 * Objective  : Observe the key states of a Java thread lifecycle:
 *              NEW, RUNNABLE, TIMED_WAITING, and TERMINATED.
 * Compile    : javac ThreadLifeCycleDemo.java
 * Run        : java ThreadLifeCycleDemo
 * Sample Output:
 * === Thread Life Cycle Demo ===
 * 1. After creating thread : NEW
 * 2. Right after start()   : RUNNABLE
 *    [LifecycleWorker] Entering sleep...
 * 3. While thread sleeps   : TIMED_WAITING
 *    [LifecycleWorker] Woke up and finishing.
 * 4. After join() completes: TERMINATED
 */

class TlStateWorker implements Runnable {
    @Override
    public void run() {
        System.out.println("   [LifecycleWorker] Entering sleep...");
        try {
            // Putting the thread to sleep moves it to TIMED_WAITING
            Thread.sleep(600);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("   [LifecycleWorker] Woke up and finishing.");
    }
}

public class ThreadLifeCycleDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Thread Life Cycle Demo ===");

        // Thread object created, but start() has not been called yet -> NEW
        Thread worker = new Thread(new TlStateWorker(), "LifecycleWorker");
        System.out.println("1. After creating thread : " + worker.getState());

        // Calling start() moves the thread to RUNNABLE
        worker.start();
        System.out.println("2. Right after start()   : " + worker.getState());

        // Give worker time to enter Thread.sleep(600)
        Thread.sleep(200);
        System.out.println("3. While thread sleeps   : " + worker.getState());

        // Wait until the worker thread finishes its run() method
        worker.join();
        System.out.println("4. After join() completes: " + worker.getState());
    }
}
