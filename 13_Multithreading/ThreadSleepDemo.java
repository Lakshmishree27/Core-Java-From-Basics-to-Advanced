/*
 * Topic      : Multithreading
 * Program    : ThreadSleepDemo.java
 * Objective  : Demonstrate pausing the current thread using Thread.sleep() and measuring
 *              approximate elapsed time while handling InterruptedException.
 * Compile    : javac ThreadSleepDemo.java
 * Run        : java ThreadSleepDemo
 * Sample Output:
 * === Thread.sleep() Demo ===
 * Starting countdown...
 * T-minus 5
 * T-minus 4
 * T-minus 3
 * T-minus 2
 * T-minus 1
 * Lift off!
 * Countdown completed in ~1505 ms
 */

public class ThreadSleepDemo {
    public static void main(String[] args) {
        System.out.println("=== Thread.sleep() Demo ===");
        System.out.println("Starting countdown...");

        long startTime = System.currentTimeMillis();

        for (int count = 5; count >= 1; count--) {
            System.out.println("T-minus " + count);
            try {
                // Pause the currently executing thread for 300 milliseconds
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println("Countdown interrupted!");
                Thread.currentThread().interrupt(); // Preserve interrupt status
                return;
            }
        }

        long elapsed = System.currentTimeMillis() - startTime;
        System.out.println("Lift off!");
        System.out.println("Countdown completed in ~" + elapsed + " ms");
    }
}
