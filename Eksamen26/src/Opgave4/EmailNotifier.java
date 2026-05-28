package Opgave4;

public class EmailNotifier implements Notifier {

    String recipient;

    public EmailNotifier(String recipient){
        this.recipient = recipient;
    }


    @Override
    public void send(String message) {
        System.out.println(message + " " + recipient);
    }
}
