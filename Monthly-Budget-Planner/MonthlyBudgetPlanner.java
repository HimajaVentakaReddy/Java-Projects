import java.util.Scanner;

public class MonthlyBudgetPlanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter monthly income (Rs.): ");
        double income = sc.nextDouble();

        System.out.print("Enter food expenses: ");
        double food = sc.nextDouble();

        System.out.print("Enter travel expenses: ");
        double travel = sc.nextDouble();

        System.out.print("Enter shopping expenses: ");
        double shopping = sc.nextDouble();

        System.out.print("Enter other expenses: ");
        double other = sc.nextDouble();

        if (income <= 0 || food < 0 || travel < 0 ||
            shopping < 0 || other < 0) {
            System.out.println("Invalid input!");
        } else {
            double total = food + travel + shopping + other;
            double balance = income - total;

            System.out.println("\n===== MONTHLY BUDGET REPORT =====");
            System.out.println("Monthly Income: Rs. " + income);
            System.out.println("Total Expenses: Rs. " + total);
            System.out.println("Remaining Balance: Rs. " + balance);

            if (balance > 0) {
                System.out.println("Status: Within Budget");
            } else if (balance == 0) {
                System.out.println("Status: Entire income spent");
            } else {
                System.out.println("Status: Budget exceeded");
            }
        }

        sc.close();
    }
}

