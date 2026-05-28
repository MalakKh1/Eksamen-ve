package Opgave3;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class SalesReader {

    String filePath;
    ArrayList<Integer> sales = new ArrayList<>();


    public SalesReader(String filePath){
        this.filePath = filePath;
        this.sales = new ArrayList<>();
    }

    public void readFile(){
        try {

            File Sales = new File(filePath);
            Scanner sc = new Scanner(Sales);
            while (sc.hasNextLine()) {
                String linje = sc.nextLine();
                System.out.println(linje);
            }
        }catch(IOException e){
            System.out.println("Noget gik galt");
        }
    }

    public int total(){

    }

    public double average(){

    }

    public int max(){

    }



}
