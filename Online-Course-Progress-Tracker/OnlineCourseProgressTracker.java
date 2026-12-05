import java.util.Scanner;

public class OnlineCourseProgressTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter course name: ");
        String course = sc.nextLine();

        System.out.print("Enter total lessons: ");
        int total = sc.nextInt();

        System.out.print("Enter completed lessons: ");
        int completed = sc.nextInt();

        if (total <= 0 || completed < 0 || completed > total) {
            System.out.println("Invalid course details!");
        } else {
            double progress = (completed * 100.0) / total;

            System.out.println("\n===== COURSE PROGRESS =====");
            System.out.println("Course: " + course);
            System.out.println("Total Lessons: " + total);
            System.out.println("Completed Lessons: " + completed);
            System.out.printf("Progress: %.2f%%%n", progress);

            if (completed == total) {
                System.out.println("Status: Course Completed!");
            } else {
                System.out.println("Remaining Lessons: " + (total - completed));
                System.out.println("Status: In Progress");
            }
        }

        sc.close();
    }
}

