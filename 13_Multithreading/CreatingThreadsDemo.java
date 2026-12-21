/*
 * Topic      : Multithreading
 * Program    : CreatingThreadsDemo.java
 * Objective  : Demonstrate the three common ways to create and start threads in Java:
 *              extending Thread, implementing Runnable, and passing a Lambda expression.
 * Compile    : javac CreatingThreadsDemo.java
 * Run        : java CreatingThreadsDemo
 * Sample Output:
 * === Creating Threads in Java ===
 * [Thread Subclass] Task running on: Worker-Thread-Class
 * [Runnable Class] Task running on: Worker-Runnable
 * [Lambda Runnable] Task running on: Worker-Lambda
 * All three threads have finished executing!
 *
 * Note: Because thread scheduling is controlled by the OS/JVM, the order of the
 *       three task lines may vary between runs.
 */

// Approach 1: Extending the Thread class
class CtWorkerThread extends Thread {
    public CtWorkerThread(String name) {
        super(name); // Pass custom thread name to Thread constructor
    }

    @Override
    public void run() {
        System.out.println("[Thread Subclass] Task running on: " + Thread.currentThread().getName());
    }
}

// Approach 2: Implementing the Runnable interface (preferred when extending another class)
class CtWorkerRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("[Runnable Class] Task running on: " + Thread.currentThread().getName());
    }
}

public class CreatingThreadsDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Creating Threads in Java ===");

        // 1. Thread via subclass
        Thread thread1 = new CtWorkerThread("Worker-Thread-Class");

        // 2. Thread via Runnable implementation
        CtWorkerRunnable task = new CtWorkerRunnable();
        Thread thread2 = new Thread(task, "Worker-Runnable");

        // 3. Thread via Java 8 Lambda expression (since Runnable is a functional interface)
        Thread thread3 = new Thread(
            () -> System.out.println("[Lambda Runnable] Task running on: " + Thread.currentThread().getName()),
            "Worker-Lambda"
        );

        // Always call start(), NOT run(), to launch a new thread of execution
        thread1.start();
        thread2.start();
        thread3.start();

        // Wait for all three threads to finish before printing final summary
        thread1.join();
        thread2.join();
        thread3.join();

        System.out.println("All three threads have finished executing!");
    }
}
