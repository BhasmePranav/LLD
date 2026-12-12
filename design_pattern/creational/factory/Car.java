package creational.factory;


public class Car implements Vehicle{


    @Override
    public void start() {
        System.out.println("CAR has Started");

    }

    @Override
    public void stop() {
        System.out.println("CAR has Stopped");
    }
}
