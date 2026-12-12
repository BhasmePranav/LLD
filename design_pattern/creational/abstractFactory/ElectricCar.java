package creational.abstractFactory;

public class ElectricCar implements Car{

    @Override
    public void start() {
        System.out.println("ELECTRIC car has STARTED");
    }

    @Override
    public void stop() {
        System.out.println("ELECTRIC car has STOPPED");
    }
}
