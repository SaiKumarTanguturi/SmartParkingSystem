public class Car extends Vehicle {
    public Car(String vehicleNumber) {
        super(vehicleNumber);
    }

    @Override
    public double calculateCharge() {
        return 30 + (getParkingMinutes() * 0.16);
    }
}
