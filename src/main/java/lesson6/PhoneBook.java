package lesson6;

import java.util.ArrayList;
import java.util.HashMap;

public class PhoneBook {
    private HashMap<String, ArrayList<String>> contacts = new HashMap<>();

    public void add(String surname, String phone) {
        if (!contacts.containsKey(surname)) {
            contacts.put(surname, new ArrayList<>());
        }

        contacts.get(surname).add(phone);
    }

    public ArrayList<String> get(String surname) {
        if (contacts.containsKey(surname)) {
            return contacts.get(surname);
        }

        return new ArrayList<>();
    }
}
