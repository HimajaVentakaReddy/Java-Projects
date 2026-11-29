import java.util.Scanner;

public class ProductWarrantyChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product name: ");
        String product = sc.nextLine();

        System.out.print("Enter warranty period (months): ");
        int warranty = sc.nextInt();

        System.out.print("Enter months since purchase: ");
        int used = sc.nextInt();

        if (warranty <= 0 || used < 0) {
            System.out.println("Invalid input!");
        } else if (used <= warranty) {
            System.out.println(product + " is under warranty.");
            System.out.println("Remaining months: " + (warranty - used));
        } else {
            System.out.println("Warranty has expired.");
        }

        sc.close();
    }
}

