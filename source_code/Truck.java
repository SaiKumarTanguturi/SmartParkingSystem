public class Truck extends Vehicle {
    public Truck(String vehicleNumber) {
        super(vehicleNumber);
    }

    @Override
    public double calculateCharge() {
        
        return 50 + (getParkingMinutes() * 0.33);
    }
}
