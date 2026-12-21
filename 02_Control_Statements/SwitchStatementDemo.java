/*
 * Topic         : 02_Control_Statements
 * Program       : SwitchStatementDemo.java
 * Objective     : Map a day number (1-7) to its day name using classic Java 8 switch syntax.
 * Compile       : javac SwitchStatementDemo.java
 * Run           : java SwitchStatementDemo
 * Sample Input  :
 * 3
 * Sample Output :
 * Enter day number (1-7): 3
 * Day: Wednesday
 */

import java.util.Scanner;

public class SwitchStatementDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter day number (1-7): ");
        int dayNumber = scanner.nextInt();

        String dayName;

        // Classic Java 8 switch statement; break prevents fall-through to the next case.
        switch (dayNumber) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day number (must be 1 to 7)";
                break;
        }

        System.out.println("Day: " + dayName);
        scanner.close();
    }
}
