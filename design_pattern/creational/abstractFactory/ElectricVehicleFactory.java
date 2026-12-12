package creational.abstractFactory;

public class ElectricVehicleFactory implements VehicleAbstractFactory{


    @Override
    public Car getCar() {
        return new ElectricCar();
    }

    @Override
    public Bike getBike() {
        return new ElectricBike();
    }
}
