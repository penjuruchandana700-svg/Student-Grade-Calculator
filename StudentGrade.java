
import java.util.Scanner;

public class StudentGrade {

    // Method to calculate total marks
    static int calculateTotal(int m1, int m2, int m3) {
        return m1 + m2 + m3;
    }

    // Method to calculate percentage
    static double calculatePercentage(int total, int maxMarks) {
        return (double) total / maxMarks * 100;
    }

    // Method to calculate grade
    static String calculateGrade(double percentage) {
        if (percentage >= 90) {
            return "A";
        } else if (percentage >= 75) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 40) {
            return "D";
        } else {
            return "Fail";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks in Subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter marks in Subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter marks in Subject 3: ");
        int m3 = sc.nextInt();

        int total = calculateTotal(m1, m2, m3);

        double percentage = calculatePercentage(total, 300);

        String grade = calculateGrade(percentage);

        System.out.println("\nTotal Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);

        sc.close();
    }
}
