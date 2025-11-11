import java.io.File;

public class ReportGenerator {
    public static void clearOldReports() {
        File file = new File("transactions.txt");
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("Old transaction report cleared!");
            } else {
                System.out.println("Failed to clear old transactions!");
            }
        } else {
            System.out.println("No old transactions found.");
        }
    }
}
