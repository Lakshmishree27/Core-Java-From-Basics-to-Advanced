/*
 * Topic         : 01_Java_Basics
 * Program       : IncrementDecrementDemo.java
 * Objective     : Explain the difference between pre-increment/decrement and post-increment/decrement.
 * Compile       : javac IncrementDecrementDemo.java
 * Run           : java IncrementDecrementDemo
 * Sample Output :
 * Initial x = 5
 * Pre-increment (++x) returns : 6, x is now: 6
 * Post-increment (x++) returns: 6, x is now: 7
 * Pre-decrement (--x) returns : 6, x is now: 6
 * Post-decrement (x--) returns: 6, x is now: 5
 */

public class IncrementDecrementDemo {

    public static void main(String[] args) {
        int x = 5;
        System.out.println("Initial x = " + x);

        // Pre-increment: increments x FIRST, then uses the new value.
        int preInc = ++x;
        System.out.println("Pre-increment (++x) returns : " + preInc + ", x is now: " + x);

        // Post-increment: uses the current value FIRST, then increments x.
        int postInc = x++;
        System.out.println("Post-increment (x++) returns: " + postInc + ", x is now: " + x);

        // Pre-decrement: decrements x FIRST, then uses the new value.
        int preDec = --x;
        System.out.println("Pre-decrement (--x) returns : " + preDec + ", x is now: " + x);

        // Post-decrement: uses the current value FIRST, then decrements x.
        int postDec = x--;
        System.out.println("Post-decrement (x--) returns: " + postDec + ", x is now: " + x);
    }
}
