import java.util.Scanner;

public class StudentExamCountdownPlanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter subject name: ");
        String subject = sc.nextLine();

        System.out.print("Enter days remaining for exam: ");
        int days = sc.nextInt();

        System.out.print("Enter total chapters: ");
        int chapters = sc.nextInt();

        System.out.print("Enter completed chapters: ");
        int completed = sc.nextInt();

        if (days <= 0 || chapters <= 0 || completed < 0 || completed > chapters) {
            System.out.println("Invalid input!");
        } else {
            int remaining = chapters - completed;
            int dailyTarget = (remaining + days - 1) / days;

            System.out.println("\n===== EXAM PLAN =====");
            System.out.println("Subject: " + subject);
            System.out.println("Days remaining: " + days);
            System.out.println("Chapters remaining: " + remaining);
            System.out.println("Daily chapter target: " + dailyTarget);

            if (remaining == 0) {
                System.out.println("All chapters completed! Start revision.");
            } else {
                System.out.println("Keep studying and follow your daily target!");
            }
        }

        sc.close();
    }
}


