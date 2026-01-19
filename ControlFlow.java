
import java.util.Scanner;

   public class ControlFlow {


    // Method to validate marks
    public static boolean isValidMarks(int marks) {
        return marks >= 0 && marks <= 100;
    }

    // Method to calculate percentage
    public static double calculatePercentage(int totalMarks, int subjects) {
        return (double) totalMarks / subjects;
    }

    // Method to assign grade using switch
    public static char assignGrade(double percentage) {
        switch ((int) percentage / 10) {
            case 10:
            case 9:
                return 'A';
            case 8:
                return 'B';
            case 7:
                return 'C';
            case 6:
                return 'D';
            case 5:
                return 'E';
            default:
                return 'F';
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("\nEnter number of subjects: ");
            int subjects = sc.nextInt();

            int totalMarks = 0;

            for (int i = 1; i <= subjects; i++) {
                System.out.print("Enter marks for subject " + i + ": ");
                int marks = sc.nextInt();

                // Validation logic
                if (!isValidMarks(marks)) {
                    System.out.println("Invalid marks! Enter value between 0 and 100.");
                    i--; // retry same subject
                    continue;
                }
                totalMarks += marks;
            }

            double percentage = calculatePercentage(totalMarks, subjects);
            char grade = assignGrade(percentage);

            // Final result summary
            System.out.println("\n----- RESULT SUMMARY -----");
            System.out.println("Total Marks : " + totalMarks);
            System.out.println("Percentage  : " + percentage + "%");
            System.out.println("Grade       : " + grade);

            // Loop control
            System.out.print("\nDo you want to enter another student? (yes/no): ");
            String choice = sc.next();

            if (choice.equalsIgnoreCase("no")) {
                break;
            }
        }

        sc.close();
        System.out.println("\nProgram Ended.");
    }
}

    

