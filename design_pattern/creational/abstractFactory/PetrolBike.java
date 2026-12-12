package creational.abstractFactory;
public class PetrolBike implements Bike{


    @Override
    public void start() {
        System.out.println("PETROL bike has STARTED");
    }

    @Override
    public void stop() {
        System.out.println("PETROL bike has STOPPED");
    }
}
