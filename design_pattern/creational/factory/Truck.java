package creational.factory;

public class Truck implements Vehicle{


    @Override
    public void start() {
        System.out.println("TRUCK has Started");

    }

    @Override
    public void stop() {
        System.out.println("TRUCK has Stopped");
    }
}
