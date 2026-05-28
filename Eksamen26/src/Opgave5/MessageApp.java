package Opgave5;

import java.util.ArrayList;
import java.util.Scanner;

public class MessageApp {

     ArrayList<String> messages = new ArrayList<>();
        TextUI ui = new TextUI();

    public void add(String msg){
        messages.add(msg);
        System.out.println("Besked tilføjet");
    }

    public ArrayList<String> listAllMessages(){
        System.out.println("Alle beskeder: ");

        for (String m: messages){
    System.out.println("- " + m);
}
    return messages;
    }

    public void start(){
        boolean start = true;
        while (start){
            System.out.println("Menu");
            System.out.println("1. Tilføj besked");
            System.out.println("2. vis alle beskeder");
            System.out.println("3. afslut");

            int valg = ui.promptInt("Væl mellem 1-3");


            switch (valg){
                case 1:
                    String input = ui.promptTxt("Tilføj en besked");
                    messages.add(input);
                    System.out.println("Beskjed tilføjet");
                    break;
                case 2:
                    listAllMessages();
                    break;
                case 3:
                    start = false;
                    break;
                default:
                    System.out.println("Ugyldigt valg");
            }


        }
    }

}
