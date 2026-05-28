package Opgave6;

public class Main {

    public static void main (String[] args){

        Engine e1 = new Engine(true);
        Car c1 = new Car("BMW", e1 );

        Engine e2 = new Engine(false);
        Car c2 = new Car("Audi", e2);



    }

}
