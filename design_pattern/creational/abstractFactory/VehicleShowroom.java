package creational.abstractFactory;
public class VehicleShowroom {

    public static void main(String[] args) {

        VehicleAbstractFactory fact1 = new PetrolVehicleFactory();
        VehicleAbstractFactory fact2 = new ElectricVehicleFactory();

        Car petrolcar = fact1.getCar();
        Bike petrolbike = fact1.getBike();

        Car electriccar = fact2.getCar();
        Bike elecbike = fact2.getBike();

        petrolcar.start();
        petrolcar.stop();

        petrolbike.start();
        petrolbike.stop();

        electriccar.start();
        electriccar.stop();

        elecbike.start();
        elecbike.stop();
    }
}
