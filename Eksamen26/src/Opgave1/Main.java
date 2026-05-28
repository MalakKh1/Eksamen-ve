package Opgave1;

public class Main {
    public static void main(String[] args) {


        BankAccount b1 = new BankAccount("Malak", 1000);
        BankAccount b2 = new BankAccount("Zak", 5);


        System.out.println(b1.getBalance());
 System.out.println(b2.getBalance());
        b1.transfer(b2,500);
        System.out.println("Nu har "  + b2.getBalance());
    }
}