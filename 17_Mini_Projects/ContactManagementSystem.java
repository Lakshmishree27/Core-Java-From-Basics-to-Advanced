/*
 * Topic      : Mini Projects
 * Program    : ContactManagementSystem.java
 * Objective  : Build a menu-driven console contact manager supporting add, view all,
 *              search by name, update phone/email, and delete contact using ArrayList.
 * Compile    : javac ContactManagementSystem.java
 * Run        : java ContactManagementSystem
 * Sample Input:
 * 1
 * Meera Nair
 * 9876543210
 * meera@example.com
 * 2
 * 3
 * Meera
 * 4
 * Meera Nair
 * 9123456789
 * meera.nair@example.com
 * 5
 * Meera Nair
 * 6
 * Sample Output:
 * === Contact Management System ===
 *
 * --- Menu ---
 * 1. Add Contact
 * 2. View All Contacts
 * 3. Search Contact by Name
 * 4. Update Phone/Email
 * 5. Delete Contact
 * 6. Exit
 * Enter choice: 1
 * Enter Name: Meera Nair
 * Enter Phone Number: 9876543210
 * Enter Email: meera@example.com
 * Contact added successfully!
 *
 * ...
 * Enter choice: 2
 * Name            Phone           Email
 * ---------------------------------------------------------
 * Meera Nair      9876543210      meera@example.com
 *
 * ...
 * Enter choice: 3
 * Enter name keyword to search: Meera
 * Matching Contacts:
 *   Name: Meera Nair | Phone: 9876543210 | Email: meera@example.com
 *
 * ...
 * Enter choice: 4
 * Enter exact Contact Name to update: Meera Nair
 * Enter new Phone Number: 9123456789
 * Enter new Email: meera.nair@example.com
 * Contact updated successfully!
 *
 * ...
 * Enter choice: 5
 * Enter exact Contact Name to delete: Meera Nair
 * Contact deleted successfully!
 *
 * ...
 * Enter choice: 6
 * Exiting Contact Management System. Goodbye!
 */

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

// Unique helper model class for ContactManagementSystem
class CmsContact {
    private final String name;
    private String phone;
    private String email;

    public CmsContact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

public class ContactManagementSystem {
    private static final List<CmsContact> contacts = new ArrayList<CmsContact>();

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }

    private static String readNonEmpty(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    private static CmsContact findExactByName(String name) {
        for (CmsContact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    private static void addContact(Scanner scanner) {
        String name = readNonEmpty(scanner, "Enter Name: ");
        if (findExactByName(name) != null) {
            System.out.println("A contact named '" + name + "' already exists.");
            return;
        }
        String phone = readNonEmpty(scanner, "Enter Phone Number: ");
        String email = readNonEmpty(scanner, "Enter Email: ");
        if (!email.contains("@")) {
            System.out.println("Warning: Email should contain '@'. Contact not saved.");
            return;
        }
        contacts.add(new CmsContact(name, phone, email));
        System.out.println("Contact added successfully!");
    }

    private static void viewAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts saved yet.");
            return;
        }
        System.out.printf("%-15s %-15s %s%n", "Name", "Phone", "Email");
        System.out.println("---------------------------------------------------------");
        for (CmsContact c : contacts) {
            System.out.printf("%-15s %-15s %s%n", c.getName(), c.getPhone(), c.getEmail());
        }
    }

    private static void searchByName(Scanner scanner) {
        String keyword = readNonEmpty(scanner, "Enter name keyword to search: ").toLowerCase();
        boolean found = false;
        for (CmsContact c : contacts) {
            if (c.getName().toLowerCase().contains(keyword)) {
                if (!found) {
                    System.out.println("Matching Contacts:");
                    found = true;
                }
                System.out.println("  Name: " + c.getName()
                    + " | Phone: " + c.getPhone()
                    + " | Email: " + c.getEmail());
            }
        }
        if (!found) {
            System.out.println("No contacts matched '" + keyword + "'.");
        }
    }

    private static void updateContact(Scanner scanner) {
        String name = readNonEmpty(scanner, "Enter exact Contact Name to update: ");
        CmsContact contact = findExactByName(name);
        if (contact == null) {
            System.out.println("Contact not found.");
            return;
        }
        String newPhone = readNonEmpty(scanner, "Enter new Phone Number: ");
        String newEmail = readNonEmpty(scanner, "Enter new Email: ");
        if (!newEmail.contains("@")) {
            System.out.println("Invalid email format. Update cancelled.");
            return;
        }
        contact.setPhone(newPhone);
        contact.setEmail(newEmail);
        System.out.println("Contact updated successfully!");
    }

    private static void deleteContact(Scanner scanner) {
        String name = readNonEmpty(scanner, "Enter exact Contact Name to delete: ");
        Iterator<CmsContact> iterator = contacts.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getName().equalsIgnoreCase(name)) {
                iterator.remove();
                System.out.println("Contact deleted successfully!");
                return;
            }
        }
        System.out.println("Contact not found.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Contact Management System ===");

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("--- Menu ---");
            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Search Contact by Name");
            System.out.println("4. Update Phone/Email");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");

            int choice = readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1:
                    addContact(scanner);
                    break;
                case 2:
                    viewAllContacts();
                    break;
                case 3:
                    searchByName(scanner);
                    break;
                case 4:
                    updateContact(scanner);
                    break;
                case 5:
                    deleteContact(scanner);
                    break;
                case 6:
                    running = false;
                    System.out.println("Exiting Contact Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 6.");
            }
        }
        scanner.close();
    }
}
