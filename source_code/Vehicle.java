import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public abstract class Vehicle {
    private String vehicleNumber;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public Vehicle(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
        this.entryTime = LocalDateTime.now();
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public long getParkingMinutes() {
        if (exitTime == null) return 0;
        return ChronoUnit.MINUTES.between(entryTime, exitTime);
    }

    public abstract double calculateCharge();

    @Override
    public String toString() {
        return vehicleNumber + " | " + this.getClass().getSimpleName() +
                " | Entry: " + entryTime +
                (exitTime != null ? " | Exit: " + exitTime : "");
    }
}
