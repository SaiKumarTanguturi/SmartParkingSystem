import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class ParkingLot {
    private ArrayList<ParkingSlot> slots;
    private double totalRevenue;
    private final String dataFile = "parking_data.txt";
    private final String transactionFile = "transactions.txt";

    public ParkingLot(int capacity) {
        slots = new ArrayList<>();
        for (int i = 1; i <= capacity; i++) {
            slots.add(new ParkingSlot(i));
        }
        loadData();
    }

    public void parkVehicle(Vehicle vehicle) {
        for (ParkingSlot slot : slots) {
            if (!slot.isOccupied()) {
                slot.parkVehicle(vehicle);
                System.out.println("Vehicle parked in slot " + slot.getSlotNumber());
                saveData();
                return;
            }
        }
        System.out.println("No Available slots!");
    }

    public void removeVehicle(String vehicleNumber) {
        for (ParkingSlot slot : slots) {
            if (slot.isOccupied() && slot.getVehicle().getVehicleNumber().equals(vehicleNumber)) {
                Vehicle v = slot.getVehicle();
                v.setExitTime(LocalDateTime.now());
                double charge = v.calculateCharge();
                totalRevenue += charge;
                slot.removeVehicle();
                System.out.println("Vehicle " + vehicleNumber + " removed.");
                System.out.println("Parking Duration: " + v.getParkingMinutes() + " minutes");
                System.out.println("Parking Fee: ₹" + String.format("%.2f", charge));

                logTransaction(vehicleNumber, charge);
                saveData();
                return;
            }
        }
        System.out.println("Vehicle not found!");
    }

    private void logTransaction(String vehicleNumber, double charge) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(transactionFile, true))) {
            writer.write(LocalDate.now() + "," + vehicleNumber + "," + charge);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error logging transaction!");
        }
    }

    public void displayStatus() {
        for (ParkingSlot slot : slots) {
            System.out.println(slot);
        }
    }

    public void showAdminReport() {
        System.out.println("\n=== Admin Report ===");
        System.out.println("Total Revenue: " + String.format("%.2f", totalRevenue));
        long occupied = slots.stream().filter(ParkingSlot::isOccupied).count();
        System.out.println("Currently Occupied Slots: " + occupied + "/" + slots.size());
    }

    public void generateMonthlyReport(int month, int year) {
        double monthlyRevenue = 0;
        int vehicles = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(transactionFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                LocalDate date = LocalDate.parse(data[0]);
                if (date.getMonthValue() == month && date.getYear() == year) {
                    monthlyRevenue += Double.parseDouble(data[2]);
                    vehicles++;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading transactions!");
        }
        System.out.println("\nMonthly Report (" + month + "/" + year + ")");
        System.out.println("Total Vehicles: " + vehicles);
        System.out.println("Total Revenue: ₹" + String.format("%.2f", monthlyRevenue));
    }

    private void saveData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFile))) {
            writer.write(String.valueOf(totalRevenue));
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    private void loadData() {
        try (BufferedReader reader = new BufferedReader(new FileReader(dataFile))) {
            totalRevenue = Double.parseDouble(reader.readLine());
        } catch (FileNotFoundException e) {
            totalRevenue = 0;
        } catch (IOException e) {
            System.out.println("Error loading data!");
        }
    }
}
