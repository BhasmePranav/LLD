package creational.abstractFactory;

public class ElectricBike implements Bike{

    @Override
    public void start() {
        System.out.println("ELECTRIC bike has STARTED");
    }

    @Override
    public void stop() {
        System.out.println("ELECTRIC bike has STOPPED");
    }
}
