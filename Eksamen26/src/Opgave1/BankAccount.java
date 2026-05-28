package Opgave1;

public class BankAccount {

    private String owner;
    private double balance;


    public BankAccount(String owner, double balance){
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount){
        balance+=amount;
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println(owner + " Du har ikke nok penge");
        }
    }

        public void transfer (BankAccount target,double amount){
            this.withdraw(amount);
            target.deposit(amount);
            System.out.println(this.owner + " har overført " + amount + " til " + target.owner);
        }

        public double getBalance () {
            System.out.println(owner + " har " + balance + "Kr.");
            return balance;
        }

    }


