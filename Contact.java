   /**
 * Represents a single contact with a name, phone number, and email address.
 * This class is the blueprint for all contact objects.
 */
public class Contact {
    // --- PROPERTIES ---
    // These variables store the data for each contact.
    // 'private' means they can only be accessed by methods within this class.
    private String name;
    private String phoneNumber; // This will be the unique identifier (our key in the HashMap)
    private String email;

    // --- CONSTRUCTOR ---
    /**
     * Constructs a new Contact object.
     * @param name The contact's name.
     * @param phoneNumber The contact's phone number.
     * @param email The contact's email address.
     */
    public Contact(String name, String phoneNumber, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    // --- GETTERS AND SETTERS ---
    // These are public methods to safely access and modify the private properties.

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    // --- TOSTRING METHOD ---
    /**
     * Returns a user-friendly string representation of the contact.
     * This is useful for printing the contact's details.
     * TO-DO: You can format this to look cleaner if you like.
     */
    @Override
    public String toString() {
        return "Contact -> Name: " + name + ", Phone: " + phoneNumber + ", Email: " + email;
    }
}