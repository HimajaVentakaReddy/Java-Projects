import java.util.Scanner;

public class EmployeeLeaveBalanceTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter employee name: ");
        String name = sc.nextLine();

        System.out.print("Enter total leave days: ");
        int total = sc.nextInt();

        System.out.print("Enter leave days used: ");
        int used = sc.nextInt();

        if (total < 0 || used < 0 || used > total) {
            System.out.println("Invalid leave details!");
        } else {
            int remaining = total - used;

            System.out.println("\n===== LEAVE REPORT =====");
            System.out.println("Employee: " + name);
            System.out.println("Total leaves: " + total);
            System.out.println("Used leaves: " + used);
            System.out.println("Remaining leaves: " + remaining);
        }

        sc.close();
    }
}

