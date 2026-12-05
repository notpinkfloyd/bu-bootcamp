import java.util.*;

public class ContactManager {
    public static void main(String[] args) {

        HashMap<String, Contact> contacts = new HashMap<>();
    
        // Step 4: Add contacts
        contacts.put("Roronoa Zoro", new Contact("Roronoa Zoro", "+1 617 555 0101"));

        contacts.put("Nico Robin", new Contact("Nico Robin", "+1 617 555 0102"));

        contacts.put("Monkey D. Luffy", new Contact("Monkey D. Luffy", "+1 617 555 0103"));

        contacts.put("Sanji", new Contact("Sanji", "+1 617 555 0104"));

        contacts.put("Nami", new Contact("Nami", "+1 617 555 0105"));

        contacts.put("Tony Tony Chopper", new Contact("Tony Tony Chopper", "+1 617 555 0106"));

        // Step 5: Look up a contact
        Contact zoro = contacts.get("Roronoa Zoro");
        if (zoro != null) {
            System.out.println("Contact found: " + zoro);
        } else {
            System.out.println("Contact not found.");
        }
        // Test a contact that does not exist
        Contact blackbeard = contacts.get("Blackbeard");

        if (blackbeard != null) {
            System.out.println("Contact found: " + blackbeard);
        } else {
            System.out.println("Contact not found.");
        }
        // Step 6: Print sorted list
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));
        System.out.println("\n=== All Contacts ===");

        for (Contact contact : sorted) {
            System.out.println(contact);
        }

    }
}