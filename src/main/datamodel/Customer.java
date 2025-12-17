package datamodel;

import java.util.Optional;

public class Customer {

    private long id = -1L;
    private String name = "";
    private String firstNames = "";
    private String contacts = "";

    // Singleton Referenzen
    private static final ContactsSplitter CONTACTS_SPLITTER = ContactsSplitter.getInstance();
    private static final NameSplitter NAME_SPLITTER = NameSplitter.getInstance();

    public Customer() {
    }

    public Customer(String name) {
        this.name(name);
    }

    // --- ID ---
    public long getId() {
        return id;
    }

    public Customer setId(long id) {
        // ID muss > 0 sein und darf nur gesetzt werden, wenn sie noch -1 ist
        if (this.id == -1L && id > 0) {
            this.id = id;
        }
        return this;
    }

    // --- Name (Nachname) ---
    public String getName() {
        return name;
    }

    public Customer setName(String name) {
        // Exakter Text für Exception gefordert:
        if (name == null) throw new IllegalArgumentException("name argument is null");
        
        // Nachname ist Pflicht: Leere Eingabe ignorieren (alten Wert behalten)
        if (name.trim().isEmpty()) {
            return this;
        }
        this.name = name;
        return this;
    }

    // --- FirstNames (Vornamen) ---
    public String getFirstNames() {
        return firstNames;
    }

    public Customer setFirstNames(String firstNames) {
        // Exakter Text ("firstName" ohne 's', "argument"):
        if (firstNames == null) throw new IllegalArgumentException("firstName argument is null");
        
        // Vornamen dürfen gelöscht werden -> Leeren String zulassen!
        this.firstNames = firstNames;
        return this;
    }

    // --- Name Logic ---
    public Customer name(String singleStringName) {
        // Exakter Text:
        if (singleStringName == null) throw new IllegalArgumentException("name argument is null");

        Optional<NameSplitter.SplitName> splitResult = NAME_SPLITTER.split(singleStringName);
        if (splitResult.isPresent()) {
            this.name = splitResult.get().name();
            this.firstNames = splitResult.get().firstNames();
        }
        return this;
    }

    // --- Contacts Internal ---
    protected String getContacts() {
        return contacts;
    }

    protected Customer setContacts(String contacts) {
        // Exakter Text ("contact" Singular):
        if (contacts == null) throw new IllegalArgumentException("contact argument is null");
        this.contacts = contacts;
        return this;
    }

    // --- Contacts API ---
    public Customer addContact(String contact) {
        // Exakter Text:
        if (contact == null) throw new IllegalArgumentException("contact argument is null");
        
        if (contact.trim().isEmpty()) return this;
        CONTACTS_SPLITTER.addContact(this, contact);
        return this;
    }

    public String contact(int i) {
        return CONTACTS_SPLITTER.contact(this, i);
    }

    public Iterable<String> getContactsAsIterable() {
        return CONTACTS_SPLITTER.contactsAsIterable(this);
    }

    public Customer removeContact(int i) {
        CONTACTS_SPLITTER.removeContact(this, i);
        return this;
    }
}