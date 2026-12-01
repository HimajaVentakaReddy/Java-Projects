import java.util.Scanner;

public class ClassroomQuizScoreTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of students!");
        } else {
            int total = 0;
            int highest = -1;

            for (int i = 1; i <= n; i++) {
                System.out.print("Enter score of student " + i + " (out of 100): ");
                int score = sc.nextInt();

                if (score < 0 || score > 100) {
                    System.out.println("Invalid score! Enter again.");
                    i--;
                    continue;
                }

                total += score;

                if (score > highest) {
                    highest = score;
                }
            }

            System.out.println("\n===== QUIZ REPORT =====");
            System.out.printf("Class average: %.2f%n", (double) total / n);
            System.out.println("Highest score: " + highest);
        }

        sc.close();
    }
}

