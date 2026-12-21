/*
 * Topic         : Strings
 * Program       : StringBufferDemo.java
 * Objective     : Demonstrate thread-safe mutable string operations using StringBuffer.
 * Compile       : javac StringBufferDemo.java
 * Run           : java StringBufferDemo
 * Sample Output :
 * Initial StringBuffer : Core
 * After append()       : Core Java
 * After insert()       : Core Modern Java
 * After replace()      : Core Secure Java
 * After delete()       : Core Java
 * After reverse()      : avaJ eroC
 * Final length         : 9
 * Capacity             : 20
 *
 * Thread-safety check (two threads appending 1000 chars each):
 * Expected length : 2000
 * Actual length   : 2000
 */

public class StringBufferDemo {
    public static void main(String[] args) throws InterruptedException {
        // StringBuffer has synchronized methods, making it thread-safe for concurrent use.
        StringBuffer buffer = new StringBuffer("Core");
        System.out.println("Initial StringBuffer : " + buffer);

        buffer.append(" Java");
        System.out.println("After append()       : " + buffer);

        buffer.insert(5, "Modern ");
        System.out.println("After insert()       : " + buffer);

        buffer.replace(5, 11, "Secure");
        System.out.println("After replace()      : " + buffer);

        buffer.delete(5, 12);
        System.out.println("After delete()       : " + buffer);

        buffer.reverse();
        System.out.println("After reverse()      : " + buffer);

        System.out.println("Final length         : " + buffer.length());
        System.out.println("Capacity             : " + buffer.capacity());

        // Demonstrating thread safety with two threads appending concurrently
        final StringBuffer shared = new StringBuffer();

        Runnable task = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 1000; i++) {
                    shared.append("A");
                }
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("\nThread-safety check (two threads appending 1000 chars each):");
        System.out.println("Expected length : 2000");
        System.out.println("Actual length   : " + shared.length());
    }
}
