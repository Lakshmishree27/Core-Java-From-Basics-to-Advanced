/*
 * Topic      : Advanced Java Concepts
 * Program    : ImmutableClassDemo.java
 * Objective  : Build a truly immutable class in Java using a final class, private final fields,
 *              no setters, and defensive copies for mutable Date and List fields.
 * Compile    : javac ImmutableClassDemo.java
 * Run        : java ImmutableClassDemo
 * Sample Output:
 * === Immutable Class Demo ===
 * Original immutable record : Employee{id=101, name='Maya', joinDate=2025-01-01, skills=[Java, SQL]}
 * After mutating caller's Date and List inputs:
 * Immutable record unchanged: Employee{id=101, name='Maya', joinDate=2025-01-01, skills=[Java, SQL]}
 * After mutating returned Date getter:
 * Immutable record unchanged: Employee{id=101, name='Maya', joinDate=2025-01-01, skills=[Java, SQL]}
 */

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

// 1. Mark class final so subclasses cannot break immutability
final class IcEmployeeProfile {
    // 2. Make all fields private and final
    private final int id;
    private final String name;
    private final Date joinDate;        // Mutable type
    private final List<String> skills;  // Mutable type

    public IcEmployeeProfile(int id, String name, Date joinDate, List<String> skills) {
        this.id = id;
        this.name = name;
        // 3. Defensive copy in constructor to isolate internal state from caller
        this.joinDate = new Date(joinDate.getTime());
        this.skills = new ArrayList<String>(skills);
    }

    // 4. Provide getters only (NO setters)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Return a defensive copy of the mutable Date
    public Date getJoinDate() {
        return new Date(joinDate.getTime());
    }

    // Return an unmodifiable view of a copy of the List
    public List<String> getSkills() {
        return Collections.unmodifiableList(new ArrayList<String>(skills));
    }

    @Override
    public String toString() {
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        fmt.setTimeZone(TimeZone.getTimeZone("UTC"));
        return "Employee{id=" + id + ", name='" + name + "', joinDate=" + fmt.format(joinDate)
            + ", skills=" + skills + "}";
    }
}

public class ImmutableClassDemo {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Immutable Class Demo ===");

        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        fmt.setTimeZone(TimeZone.getTimeZone("UTC"));

        Date inputDate = fmt.parse("2025-01-01");
        List<String> inputSkills = new ArrayList<String>();
        inputSkills.add("Java");
        inputSkills.add("SQL");

        IcEmployeeProfile profile = new IcEmployeeProfile(101, "Maya", inputDate, inputSkills);
        System.out.println("Original immutable record : " + profile);

        // Mutate the original inputs passed to the constructor
        inputDate.setTime(0L);
        inputSkills.add("Docker");
        System.out.println("After mutating caller's Date and List inputs:");
        System.out.println("Immutable record unchanged: " + profile);

        // Mutate the Date returned by the getter
        Date fetchedDate = profile.getJoinDate();
        fetchedDate.setTime(0L);
        System.out.println("After mutating returned Date getter:");
        System.out.println("Immutable record unchanged: " + profile);
    }
}
