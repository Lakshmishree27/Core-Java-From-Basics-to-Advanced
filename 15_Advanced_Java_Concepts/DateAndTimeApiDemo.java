/*
 * Topic      : Advanced Java Concepts
 * Program    : DateAndTimeApiDemo.java
 * Objective  : Demonstrate the Java 8 Date and Time API (java.time):
 *              LocalDate, LocalTime, LocalDateTime, Period, Duration,
 *              DateTimeFormatter, and ZonedDateTime.
 * Compile    : javac DateAndTimeApiDemo.java
 * Run        : java DateAndTimeApiDemo
 * Sample Output:
 * === Java 8 Date & Time API Demo ===
 * LocalDate       : 2026-03-15 (Plus 10 days: 2026-03-25)
 * LocalTime       : 09:30:00 (Plus 2 hours: 11:30:00)
 * LocalDateTime   : 2026-03-15T09:30
 * Formatted       : 15-Mar-2026 09:30 AM
 * Period          : 1 years, 2 months, 14 days
 * Duration        : 90 minutes (5400 seconds)
 * ZonedDateTime   : 2026-03-15T09:30Z[UTC] -> 2026-03-15T05:30-04:00[America/New_York]
 */

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class DateAndTimeApiDemo {
    public static void main(String[] args) {
        System.out.println("=== Java 8 Date & Time API Demo ===");

        // 1. LocalDate (date only, immutable)
        LocalDate date = LocalDate.of(2026, 3, 15);
        System.out.println("LocalDate       : " + date + " (Plus 10 days: " + date.plusDays(10) + ")");

        // 2. LocalTime (time only, immutable)
        LocalTime time = LocalTime.of(9, 30, 0);
        System.out.println("LocalTime       : " + time + " (Plus 2 hours: " + time.plusHours(2) + ")");

        // 3. LocalDateTime (date + time without timezone)
        LocalDateTime dateTime = LocalDateTime.of(date, time);
        System.out.println("LocalDateTime   : " + dateTime);

        // 4. DateTimeFormatter for custom formatting
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a");
        System.out.println("Formatted       : " + dateTime.format(formatter));

        // 5. Period (date-based difference: years, months, days)
        LocalDate laterDate = LocalDate.of(2027, 5, 29);
        Period period = Period.between(date, laterDate);
        System.out.println("Period          : " + period.getYears() + " years, "
            + period.getMonths() + " months, " + period.getDays() + " days");

        // 6. Duration (time-based difference: hours, minutes, seconds)
        Duration duration = Duration.between(time, time.plusMinutes(90));
        System.out.println("Duration        : " + duration.toMinutes() + " minutes ("
            + duration.getSeconds() + " seconds)");

        // 7. ZonedDateTime (timezone-aware date and time conversion)
        ZonedDateTime utcTime = ZonedDateTime.of(dateTime, ZoneId.of("UTC"));
        ZonedDateTime nyTime = utcTime.withZoneSameInstant(ZoneId.of("America/New_York"));
        System.out.println("ZonedDateTime   : " + utcTime + " -> " + nyTime);
    }
}
