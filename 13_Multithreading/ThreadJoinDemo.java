/*
 * Topic      : Multithreading
 * Program    : ThreadJoinDemo.java
 * Objective  : Show how join() coordinates thread execution so one thread waits for
 *              other threads to complete before continuing.
 * Compile    : javac ThreadJoinDemo.java
 * Run        : java ThreadJoinDemo
 * Sample Output:
 * === Thread.join() Demo ===
 * Starting preparation tasks...
 * [LoadConfig] Started.
 * [ConnectDB] Started.
 * [ConnectDB] Completed.
 * [LoadConfig] Completed.
 * Both preparation tasks finished!
 * [StartServer] Server is now accepting requests.
 */

class TjPrepTask extends Thread {
    private final String taskName;
    private final int durationMs;

    public TjPrepTask(String taskName, int durationMs) {
        super(taskName);
        this.taskName = taskName;
        this.durationMs = durationMs;
    }

    @Override
    public void run() {
        System.out.println("[" + taskName + "] Started.");
        try {
            Thread.sleep(durationMs);
        } catch (InterruptedException e) {
            System.out.println("[" + taskName + "] Interrupted.");
            Thread.currentThread().interrupt();
            return;
        }
        System.out.println("[" + taskName + "] Completed.");
    }
}

public class ThreadJoinDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Thread.join() Demo ===");
        System.out.println("Starting preparation tasks...");

        TjPrepTask loadConfig = new TjPrepTask("LoadConfig", 400);
        TjPrepTask connectDb = new TjPrepTask("ConnectDB", 250);

        loadConfig.start();
        connectDb.start();

        // Main thread pauses here until BOTH tasks terminate
        loadConfig.join();
        connectDb.join();

        System.out.println("Both preparation tasks finished!");

        // Now it is safe to start the server thread
        Thread serverThread = new Thread(
            () -> System.out.println("[StartServer] Server is now accepting requests."),
            "StartServer"
        );
        serverThread.start();
        serverThread.join();
    }
}
