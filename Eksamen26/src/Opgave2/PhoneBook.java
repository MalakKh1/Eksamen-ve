package Opgave2;

import java.util.ArrayList;

public class PhoneBook {

    ArrayList<Contact>contacts = new ArrayList<>();

    public void add(Contact c){
        contacts.add(c);
    }

public Contact findByName(String name){
        for (Contact c: contacts){
            if (c.name.equals(name)){
                System.out.println(name + " Fundet");
return c;
            }
        }
    System.out.println("Kontakt ikke fundet! Søg på ny kontakt");
    return null;
}

}
