
import java.util.Scanner;

public class ElectricityPowerConsumptionAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter previous meter reading: ");
        double previous = sc.nextDouble();

        System.out.print("Enter current meter reading: ");
        double current = sc.nextDouble();

        if (previous < 0 || current < previous) {
            System.out.println("Invalid meter readings!");
        } else {
            double units = current - previous;

            System.out.println("\n===== ELECTRICITY REPORT =====");
            System.out.println("Units consumed: " + units);

            if (units <= 100) {
                System.out.println("Usage level: Low");
            } else if (units <= 300) {
                System.out.println("Usage level: Moderate");
            } else {
                System.out.println("Usage level: High");
            }
        }

        sc.close();
    }
}
