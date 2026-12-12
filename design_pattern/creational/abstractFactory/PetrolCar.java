package creational.abstractFactory;

public class PetrolCar implements Car{

    @Override
    public void start() {
        System.out.println("PETROL car has STARTED");
    }

    @Override
    public void stop() {
        System.out.println("PETROL car has STOPPED");
    }
}
