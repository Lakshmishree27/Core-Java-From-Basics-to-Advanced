/*
 * Topic      : Multithreading
 * Program    : SynchronizationDemo.java
 * Objective  : Demonstrate preventing race conditions using a synchronized method
 *              and a synchronized block when multiple threads update shared state.
 * Compile    : javac SynchronizationDemo.java
 * Run        : java SynchronizationDemo
 * Sample Output:
 * === Synchronization Demo ===
 * Expected count (2 threads x 10000): 20000
 * Synchronized Method count         : 20000
 * Synchronized Block count          : 20000
 * Final Bank Balance (expected 1500): 1500
 */

// Shared counter protected by both a synchronized method and a synchronized block
class SyncSharedCounter {
    private int methodCount = 0;
    private int blockCount = 0;
    private final Object lock = new Object(); // Dedicated lock object

    // Synchronized method locks on 'this' instance
    public synchronized void incrementWithMethod() {
        methodCount++;
    }

    // Synchronized block locks only the critical section for finer control
    public void incrementWithBlock() {
        synchronized (lock) {
            blockCount++;
        }
    }

    public int getMethodCount() {
        return methodCount;
    }

    public int getBlockCount() {
        return blockCount;
    }
}

// Simple shared bank account to illustrate synchronized transactions
class SyncBankAccount {
    private int balance;

    public SyncBankAccount(int initialBalance) {
        this.balance = initialBalance;
    }

    public synchronized void deposit(int amount) {
        balance += amount;
    }

    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
        }
    }

    public synchronized int getBalance() {
        return balance;
    }
}

public class SynchronizationDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Synchronization Demo ===");

        final int incrementsPerThread = 10000;
        SyncSharedCounter counter = new SyncSharedCounter();

        Runnable task = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < incrementsPerThread; i++) {
                    counter.incrementWithMethod();
                    counter.incrementWithBlock();
                }
            }
        };

        Thread t1 = new Thread(task, "Counter-1");
        Thread t2 = new Thread(task, "Counter-2");
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Expected count (2 threads x 10000): " + (incrementsPerThread * 2));
        System.out.println("Synchronized Method count         : " + counter.getMethodCount());
        System.out.println("Synchronized Block count          : " + counter.getBlockCount());

        // Synchronized deposit and withdraw example
        SyncBankAccount account = new SyncBankAccount(1000);
        Thread depositor = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                account.deposit(10); // +1000 total
            }
        });
        Thread withdrawer = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                account.withdraw(5); // -500 total
            }
        });

        depositor.start();
        withdrawer.start();
        depositor.join();
        withdrawer.join();

        System.out.println("Final Bank Balance (expected 1500): " + account.getBalance());
    }
}
