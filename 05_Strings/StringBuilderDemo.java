/*
 * Topic         : Strings
 * Program       : StringBuilderDemo.java
 * Objective     : Demonstrate mutable string operations with StringBuilder
 *                 (append, insert, replace, delete, reverse, capacity).
 * Compile       : javac StringBuilderDemo.java
 * Run           : java StringBuilderDemo
 * Sample Output :
 * Initial String     : Java
 * Initial length     : 4
 * Initial capacity   : 20
 * After append()     : Java Programming
 * After insert()     : Java Core Programming
 * After replace()    : Java Advanced Programming
 * After delete()     : Java Programming
 * After reverse()    : gnimmargorP avaJ
 * Final capacity     : 42
 */

public class StringBuilderDemo {
    public static void main(String[] args) {
        // StringBuilder is mutable (modifies the same object) and NOT thread-safe,
        // making it faster than StringBuffer for single-threaded code.
        StringBuilder sb = new StringBuilder("Java");

        // Default capacity is 16 + length of initial string (16 + 4 = 20)
        System.out.println("Initial String     : " + sb);
        System.out.println("Initial length     : " + sb.length());
        System.out.println("Initial capacity   : " + sb.capacity());

        // append() adds text at the end
        sb.append(" Programming");
        System.out.println("After append()     : " + sb);

        // insert(index, text) inserts text at the specified position
        sb.insert(5, "Core ");
        System.out.println("After insert()     : " + sb);

        // replace(start, end, text) replaces characters from start to end - 1
        sb.replace(5, 9, "Advanced");
        System.out.println("After replace()    : " + sb);

        // delete(start, end) removes characters from start to end - 1
        sb.delete(5, 14);
        System.out.println("After delete()     : " + sb);

        // reverse() reverses the characters in place
        sb.reverse();
        System.out.println("After reverse()    : " + sb);

        // Capacity grows automatically as needed: (oldCapacity * 2) + 2
        System.out.println("Final capacity     : " + sb.capacity());
    }
}
