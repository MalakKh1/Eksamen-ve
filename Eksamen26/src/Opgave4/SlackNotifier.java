package Opgave4;

public class SlackNotifier implements Notifier {
    String channel;


    public SlackNotifier(String channel){
        this.channel = channel;
    }

    @Override
    public void send(String message){
        System.out.println(message + " " + channel);
    }



}

