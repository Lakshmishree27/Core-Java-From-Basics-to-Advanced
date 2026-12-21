/*
 * Topic         : Methods
 * Program       : MethodParametersDemo.java
 * Objective     : Demonstrate Java's pass-by-value behavior with primitive values,
 *                 mutable object references, arrays, and reference reassignment.
 * Compile       : javac MethodParametersDemo.java
 * Run           : java MethodParametersDemo
 * Sample Output :
 * Primitive before call : 10
 *   Inside modifyPrimitive: 99
 * Primitive after call  : 10
 *
 * Array before call     : [1, 2, 3]
 * Array after call      : [100, 2, 3]
 *
 * Object before call    : Score=50
 * Object after mutate   : Score=90
 * Object after reassign : Score=90
 */

import java.util.Arrays;

class ParamScoreBox {
    int score;

    ParamScoreBox(int score) {
        this.score = score;
    }
}

public class MethodParametersDemo {

    // Passing a primitive copies its actual value; caller variable is unchanged
    public static void modifyPrimitive(int value) {
        value = 99;
        System.out.println("  Inside modifyPrimitive: " + value);
    }

    // Passing an array copies the reference; mutating elements affects the caller's array
    public static void modifyArray(int[] arr) {
        arr[0] = 100;
    }

    // Mutating fields through the copied reference changes the original object
    public static void mutateObject(ParamScoreBox box) {
        box.score = 90;
    }

    // Reassigning the parameter reference itself does NOT affect the caller's reference
    public static void reassignObject(ParamScoreBox box) {
        box = new ParamScoreBox(500);
        // 'box' now points to a new local object; caller still points to the old one
    }

    public static void main(String[] args) {
        int number = 10;
        System.out.println("Primitive before call : " + number);
        modifyPrimitive(number);
        System.out.println("Primitive after call  : " + number);

        int[] values = {1, 2, 3};
        System.out.println("\nArray before call     : " + Arrays.toString(values));
        modifyArray(values);
        System.out.println("Array after call      : " + Arrays.toString(values));

        ParamScoreBox box = new ParamScoreBox(50);
        System.out.println("\nObject before call    : Score=" + box.score);
        mutateObject(box);
        System.out.println("Object after mutate   : Score=" + box.score);
        reassignObject(box);
        System.out.println("Object after reassign : Score=" + box.score);
    }
}
