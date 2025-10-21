import java.util.Scanner;

/**
 * This is the main entry point of our application.
 * It handles all user input and displays the menu.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ContactService contactService = new ContactService();
        boolean running = true;

        while (running) {
            System.out.println("\n--- Command-Line Contact Manager ---");
            System.out.println("1. Add a New Contact");
            System.out.println("2. Find a Contact by Phone Number");
            System.out.println("3. Display All Contacts");
            System.out.println("4. Delete a Contact");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1:
                    System.out.println("\nEnter details for the new contact:");
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Phone Number: ");
                    String phone = scanner.nextLine();
                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();
                    Contact newContact = new Contact(name, phone, email);
                    contactService.addContact(newContact);
                    break;
                case 2:
                    System.out.print("\nEnter the Phone Number to find: ");
                    String phoneToFind = scanner.nextLine();
                    Contact foundContact = contactService.findContactByPhone(phoneToFind);
                    if (foundContact != null) {
                        System.out.println("Contact Found: " + foundContact);
                    } else {
                        System.out.println("Sorry, contact not found.");
                    }
                    break;
                case 3:
                    System.out.println("\n--- All Contacts ---");
                    contactService.displayAllContacts();
                    break;
                case 4:
                    System.out.print("\nEnter the Phone Number to delete: ");
                    String phoneToDelete = scanner.nextLine();
                    contactService.deleteContact(phoneToDelete);
                    break;
                case 5:
                    // --- THIS IS THE KEY CHANGE ---
                    // Save contacts to the file before exiting the program.
                    contactService.saveContactsToFile();
                    running = false;
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }
        scanner.close();
    }
}

