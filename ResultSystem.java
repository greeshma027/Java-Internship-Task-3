import java.util.Scanner;

public class ResultSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("\nEnter student name (or EXIT to stop): ");
            String name = sc.nextLine();

            if (name.equalsIgnoreCase("EXIT")) {
                break;
            }

            int total = 0;

            for (int i = 1; i <= 3; i++) {

                System.out.print("Enter marks for subject " + i + ": ");
                int marks = sc.nextInt();

                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid marks! Enter between 0 and 100.");
                    i--;            // repeat same subject
                    continue;       // skip invalid input
                }

                total += marks;
            }

            sc.nextLine(); // clear input buffer

            double percentage = total / 3.0;
            char grade;

            // Grade calculation using if-else
            if (percentage >= 90) {
                grade = 'A';
            } else if (percentage >= 80) {
                grade = 'B';
            } else if (percentage >= 70) {
                grade = 'C';
            } else if (percentage >= 60) {
                grade = 'D';
            } else {
                grade = 'F';
            }

            // Display result
            System.out.println("\n----- Result -----");
            System.out.println("Name       : " + name);
            System.out.println("Percentage : " + percentage);
            System.out.println("Grade      : " + grade);
            System.out.println("------------------");
        }

        sc.close();
        System.out.println("\nProgram Ended.");
    }
}
