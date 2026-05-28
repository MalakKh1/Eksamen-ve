package Opgave6;

public class Car {

    String model;
    Engine engine;

public Car(String model,Engine engine) {
    this.model = model;
    this.engine = engine;
}

public void start(){
    if (!engine.isRunning()){
        engine.start();
        System.out.println("Motor startet");
    }else {
        System.out.println("Bil køre allerede");
    }
}

public void stop(){
    engine.stop();
    System.out.println("Motor stoppet");
}

}