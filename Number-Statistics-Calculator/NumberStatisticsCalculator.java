
import java.util.Scanner;

public class NumberStatisticsCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid count!");
        } else {
            int sum = 0;
            int largest = Integer.MIN_VALUE;
            int smallest = Integer.MAX_VALUE;

            for (int i = 1; i <= n; i++) {
                System.out.print("Enter number " + i + ": ");
                int number = sc.nextInt();

                sum += number;

                if (number > largest) {
                    largest = number;
                }

                if (number < smallest) {
                    smallest = number;
                }
            }

            System.out.println("\n===== NUMBER REPORT =====");
            System.out.println("Sum: " + sum);
            System.out.printf("Average: %.2f%n", (double) sum / n);
            System.out.println("Largest: " + largest);
            System.out.println("Smallest: " + smallest);
        }

        sc.close();
    }
}
