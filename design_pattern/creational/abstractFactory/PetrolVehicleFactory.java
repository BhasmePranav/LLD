package creational.abstractFactory;

public class PetrolVehicleFactory implements VehicleAbstractFactory{

    @Override
    public Car getCar() {
        return new PetrolCar();
    }

    @Override
    public Bike getBike() {
        return new PetrolBike();
    }
}
