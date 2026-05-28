package Opgave2;


public class Main {

    public static void main(String[] args) {


        PhoneBook p1 = new PhoneBook();

        Contact c1 = new Contact("Malak", "123");
        Contact c2 = new Contact("Zak", "333");
        Contact c3 = new Contact("Sara", "222");

        p1.add(c1);
        p1.add(c2);
        p1.add(c3);

        Contact find1 = p1.findByName("Malak");
        System.out.println(find1.name + " " +find1.phoneNumber);
        Contact find2 = p1.findByName("h");
        System.out.println(find2);

    }
}
