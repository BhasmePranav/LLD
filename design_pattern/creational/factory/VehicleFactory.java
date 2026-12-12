package creational.factory;


public class VehicleFactory {

    public Vehicle getVehicle(VehicleType type) {
        if (type == null) {
            throw new IllegalArgumentException("Vehicle type is required");
        }

        return switch (type) {
            case CAR -> new Car();
            case BIKE -> new Bike();
            case TRUCK -> new Truck();
        };
    }
}
