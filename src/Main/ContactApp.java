package Main;

import java.util.*;

public class ContactApp {

    static Scanner scanner = new Scanner(System.in);

    // HashMap
    static HashMap<String, Contact> contacts =
            new HashMap<>();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println("\n=== Contact Management App ===");

            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Sort Contacts");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addContact();
                    break;

                case 2:
                    viewAllContacts();
                    break;

                case 3:
                    searchContact();
                    break;

                case 4:
                    sortContacts();
                    break;

                case 5:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // Add Contact
    public static void addContact() {

        System.out.print("Enter full name: ");
        String name = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        Contact contact =
                new Contact(name, phone, email);

        contacts.put(name, contact);

        System.out.println("Contact added.");
    }

    // View All Contacts
    public static void viewAllContacts() {

        if (contacts.isEmpty()) {

            System.out.println("No contacts found.");
            return;
        }

        for (Contact contact : contacts.values()) {

            System.out.println(contact);
            System.out.println("----------------");
        }
    }

    // Search Contact
    public static void searchContact() {

        System.out.print("Enter contact name: ");

        String name = scanner.nextLine();

        Contact contact = contacts.get(name);

        if (contact == null) {

            System.out.println("Contact not found.");
            return;
        }

        System.out.println("\nContact Found:");
        System.out.println(contact);

        System.out.println("\n1. Update Contact");
        System.out.println("2. Delete Contact");
        System.out.println("3. Back");

        int option = scanner.nextInt();
        scanner.nextLine();

        switch (option) {

            case 1:
                updateContact(contact);
                break;

            case 2:
                deleteContact(name);
                break;

            case 3:
                break;

            default:
                System.out.println("Invalid option.");
        }
    }

    // Update Contact
    public static void updateContact(Contact contact) {

        System.out.print("Enter new phone number: ");
        String newPhone = scanner.nextLine();

        System.out.print("Enter new email: ");
        String newEmail = scanner.nextLine();

        contact.setPhone(newPhone);
        contact.setEmail(newEmail);

        System.out.println("Contact updated.");
    }

    // Delete Contact
    public static void deleteContact(String name) {

        contacts.remove(name);

        System.out.println("Contact deleted.");
    }

    // Sort Contacts
    public static void sortContacts() {

        if (contacts.isEmpty()) {

            System.out.println("No contacts found.");
            return;
        }

        ArrayList<String> names =
                new ArrayList<>(contacts.keySet());

        Collections.sort(names);

        System.out.println("\nSorted Contacts:");

        for (String name : names) {

            System.out.println(contacts.get(name));
            System.out.println("----------------");
        }
    }
}