package Opgave4;

public class SmsNotifier implements Notifier {

    @Override
    public void send(String message) {
       if (message.length() > 160){
           String forkortet = message.substring(0,160);
           System.out.println(forkortet);
        }else {
           System.out.println(message);
       }

    }
}
