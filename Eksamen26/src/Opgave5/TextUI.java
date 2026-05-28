package Opgave5;

import java.util.Scanner;

public class TextUI {

    Scanner sc = new Scanner(System.in);


    public String promptTxt(String msg){
        System.out.println(msg);
        return sc.nextLine();
    }

    public int promptInt(String msg){
        System.out.println(msg);
        int tal = sc.nextInt();
        sc.nextLine();
        return tal;
    }

    public String printTxt (String msg){
        System.out.println("msg");
        return msg;
    }

}
