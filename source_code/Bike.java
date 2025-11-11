public class Bike extends Vehicle {
    public Bike(String vehicleNumber) {
        super(vehicleNumber);
    }

    @Override
    public double calculateCharge() {
        return 15 + (getParkingMinutes() * 0.08);
    }
}
