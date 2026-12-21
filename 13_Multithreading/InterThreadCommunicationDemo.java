/*
 * Topic      : Multithreading
 * Program    : InterThreadCommunicationDemo.java
 * Objective  : Implement the Producer-Consumer pattern using wait() and notify()
 *              for safe inter-thread communication on a shared single-slot buffer.
 * Compile    : javac InterThreadCommunicationDemo.java
 * Run        : java InterThreadCommunicationDemo
 * Sample Output:
 * === Inter-Thread Communication Demo (Producer-Consumer) ===
 * Producer produced : Item 1
 * Consumer consumed : Item 1
 * Producer produced : Item 2
 * Consumer consumed : Item 2
 * Producer produced : Item 3
 * Consumer consumed : Item 3
 * Producer produced : Item 4
 * Consumer consumed : Item 4
 * Producer produced : Item 5
 * Consumer consumed : Item 5
 * Producer and Consumer finished safely.
 */

// Shared buffer coordinating one producer and one consumer
class ItcSharedBuffer {
    private String item;
    private boolean hasItem = false;

    public synchronized void produce(String newItem) throws InterruptedException {
        // Use a while loop to guard against spurious wakeups
        while (hasItem) {
            wait(); // Release lock and wait until consumer takes the current item
        }
        this.item = newItem;
        this.hasItem = true;
        System.out.println("Producer produced : " + newItem);
        notify(); // Wake up the waiting consumer
    }

    public synchronized String consume() throws InterruptedException {
        while (!hasItem) {
            wait(); // Release lock and wait until producer adds an item
        }
        String consumedItem = this.item;
        this.hasItem = false;
        System.out.println("Consumer consumed : " + consumedItem);
        notify(); // Wake up the waiting producer
        return consumedItem;
    }
}

public class InterThreadCommunicationDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Inter-Thread Communication Demo (Producer-Consumer) ===");

        ItcSharedBuffer buffer = new ItcSharedBuffer();
        final int totalItems = 5;

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= totalItems; i++) {
                    buffer.produce("Item " + i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= totalItems; i++) {
                    buffer.consume();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Consumer");

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        System.out.println("Producer and Consumer finished safely.");
    }
}
