package creational.factory;

public class VehicleManager {

    public static void main(String[] args) {

        VehicleFactory vf = new VehicleFactory();
        Vehicle v1 = vf.getVehicle(VehicleType.CAR);
        Vehicle v2 = vf.getVehicle(VehicleType.TRUCK);
        Vehicle v3 = vf.getVehicle(VehicleType.BIKE);

        v1.start();
        v1.stop();

        v2.start();
        v2.stop();


        v3.start();
        v3.stop();
    }
}
