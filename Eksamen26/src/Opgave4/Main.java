package Opgave4;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Notifier>notifiers = new ArrayList<>();

        EmailNotifier e1 = new EmailNotifier("Malak");
        SlackNotifier s1 = new SlackNotifier("WhatsApp");
        SmsNotifier n1 = new SmsNotifier();

        notifiers.add(e1);
        notifiers.add(s1);
        notifiers.add(n1);

        noitfyAll(notifiers, "a".repeat(159) + "SLut");

    }
    public static void noitfyAll(ArrayList<Notifier>notifiers, String message){
        for (Notifier n : notifiers){
            n.send(message);
        }
    }


}

