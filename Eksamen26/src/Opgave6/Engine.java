package Opgave6;

public class Engine {
    boolean running;

    public Engine(boolean running){
        this.running = running;
    }

    public void start(){
        running = true;
    }

    public void stop(){
running = false;
    }

    public boolean isRunning(){
return running;
    }


}
