import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

/**
 * This class handles all the business logic for managing contacts.
 * It includes logic for saving to and loading from a file.
 */
public class ContactService {
    private HashMap<String, Contact> contacts = new HashMap<>();
    // --- NEW: Define a filename for persistence ---
    private static final String FILE_NAME = "contacts.csv";

    public ContactService() {
        // --- NEW: Load contacts from the file when the service is created ---
        loadContactsFromFile();
    }

    public void addContact(Contact contact) {
        if (contacts.containsKey(contact.getPhoneNumber())) {
            System.out.println("Error: A contact with this phone number already exists.");
        } else {
            contacts.put(contact.getPhoneNumber(), contact);
            System.out.println("Contact added successfully!");
        }
    }

    public Contact findContactByPhone(String phoneNumber) {
        return contacts.get(phoneNumber);
    }



    public void deleteContact(String phoneNumber) {
        if (contacts.containsKey(phoneNumber)) {
            contacts.remove(phoneNumber);
            System.out.println("Contact deleted successfully.");
        } else {
            System.out.println("Error: Contact not found. Nothing to delete.");
        }
    }

    public void displayAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Your contact list is empty.");
        } else {
            for (Contact contact : contacts.values()) {
                System.out.println(contact);
            }
        }
    }

    // --- NEW: Method to save contacts to the CSV file ---
    public void saveContactsToFile() {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            // Add a header row to the CSV file
            writer.write("Name,PhoneNumber,Email\n");
            for (Contact contact : contacts.values()) {
                // Write each contact's data in CSV format
                writer.write(contact.getName() + "," + contact.getPhoneNumber() + "," + contact.getEmail() + "\n");
            }
            System.out.println("Contacts successfully saved to file.");
        } catch (IOException e) {
            System.out.println("An error occurred while saving contacts to file: " + e.getMessage());
        }
    }

    // --- NEW: Method to load contacts from the CSV file ---
    private void loadContactsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            // Skip the header line
            reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    Contact contact = new Contact(parts[0], parts[1], parts[2]);
                    // Add directly to HashMap without the success message
                    contacts.put(contact.getPhoneNumber(), contact);
                }
            }
            System.out.println("Contacts successfully loaded from file.");
        } catch (IOException e) {
            // It's okay if the file doesn't exist on the first run
            System.out.println("No existing contacts file found. Starting fresh.");
        }
    }
}

