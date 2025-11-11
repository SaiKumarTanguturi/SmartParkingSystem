import java.util.Scanner;
public class Main 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        ParkingLot lot = new ParkingLot(10); 
        int choice;
        do 
        {
            System.out.println("\n---Smart Parking System---");
            System.out.println("1.Park Vehicle");
            System.out.println("2.Remove Vehicle");
            System.out.println("3.View Parking Status");
            System.out.println("4.Admin Panel");
            System.out.println("5.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) 
            {
                case 1 -> {
                    System.out.print("Enter vehicle number: ");
                    String number = sc.nextLine();
                    System.out.print("Enter type (Car/Bike/Truck): ");
                    String type = sc.nextLine();

                    Vehicle v = switch (type.toLowerCase()) 
                    {
                        case "car" -> new Car(number);
                        case "bike" -> new Bike(number);
                        case "truck" -> new Truck(number);
                        default -> null;
                    };
                    if (v != null) lot.parkVehicle(v);
                    else System.out.println("Invalid vehicle type!");
                }

                case 2 -> {
                    System.out.print("Enter vehicle number to remove: ");
                    String number = sc.nextLine();
                    lot.removeVehicle(number);
                }

                case 3 -> lot.displayStatus();

                case 4 -> {
                    System.out.print("Enter admin password: ");
                    String pass = sc.nextLine();
                    if (pass.equals("sai@123")) {
                        int adminChoice;
                        do {
                            System.out.println("\n=== Admin Panel ===");
                            System.out.println("1. Show Summary Report");
                            System.out.println("2. Generate Monthly Report");
                            System.out.println("3. Clear Old Transactions");
                            System.out.println("4. Back");
                            System.out.print("Enter choice: ");
                            adminChoice = sc.nextInt();
                            sc.nextLine();

                            switch (adminChoice) {
                                case 1 -> lot.showAdminReport();
                                case 2 -> {
                                    System.out.print("Enter month (1-12): ");
                                    int m = sc.nextInt();
                                    System.out.print("Enter year (e.g. 2025): ");
                                    int y = sc.nextInt();
                                    lot.generateMonthlyReport(m, y);
                                }
                                case 3 -> ReportGenerator.clearOldReports();
                                case 4 -> System.out.println("Returning to main menu...");
                                default -> System.out.println("Invalid choice!");
                            }
                        } while (adminChoice != 4);
                    } else {
                        System.out.println("Wrong password!");
                    }
                }

                case 5 -> System.out.println("Thank You!");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);
        sc.close();
    }
}
