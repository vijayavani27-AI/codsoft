import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * CODSOFT Java Development Internship - Task 2: STUDENT GRADE CALCULATOR
 *
 * Takes the marks obtained (out of 100) in each subject, then:
 *  - Calculates the total marks.
 *  - Calculates the average percentage.
 *  - Assigns a grade based on the average percentage.
 *  - Displays the total, average percentage, and corresponding grade.
 */
public class StudentGradeCalculator {

    private static final int MAX_MARKS_PER_SUBJECT = 100;

    private final Scanner scanner;

    public StudentGradeCalculator() {
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        new StudentGradeCalculator().run();
    }

    public void run() {
        System.out.println("==============================================");
        System.out.println("        STUDENT GRADE CALCULATOR              ");
        System.out.println("==============================================");

        String studentName = readName("Enter the student's name: ");
        int subjectCount = readPositiveInt("Enter the number of subjects: ");

        int[] marks = new int[subjectCount];
        String[] subjectNames = new String[subjectCount];
        int totalMarks = 0;

        for (int i = 0; i < subjectCount; i++) {
            subjectNames[i] = readName("\nEnter name of subject " + (i + 1) + ": ");
            marks[i] = readMark("Enter marks for " + subjectNames[i]
                    + " (0-" + MAX_MARKS_PER_SUBJECT + "): ");
            totalMarks += marks[i];
        }

        int maxPossible = subjectCount * MAX_MARKS_PER_SUBJECT;
        double averagePercentage = (double) totalMarks / maxPossible * 100.0;
        char grade = computeGrade(averagePercentage);

        printResults(studentName, subjectNames, marks, totalMarks, maxPossible,
                averagePercentage, grade);
    }

    /**
     * Assigns a letter grade based on the average percentage.
     */
    private char computeGrade(double percentage) {
        if (percentage >= 90) return 'A';
        if (percentage >= 80) return 'B';
        if (percentage >= 70) return 'C';
        if (percentage >= 60) return 'D';
        if (percentage >= 50) return 'E';
        return 'F';
    }

    private String gradeRemark(char grade) {
        switch (grade) {
            case 'A': return "Outstanding";
            case 'B': return "Excellent";
            case 'C': return "Very Good";
            case 'D': return "Good";
            case 'E': return "Pass";
            default:  return "Fail";
        }
    }

    private void printResults(String studentName, String[] subjectNames, int[] marks,
                              int totalMarks, int maxPossible, double averagePercentage,
                              char grade) {
        System.out.println("\n==============================================");
        System.out.println("                 RESULT CARD                  ");
        System.out.println("==============================================");
        System.out.println("Student: " + studentName);
        System.out.println("----------------------------------------------");
        System.out.printf("%-25s %s%n", "Subject", "Marks");
        System.out.println("----------------------------------------------");
        for (int i = 0; i < subjectNames.length; i++) {
            System.out.printf("%-25s %d/%d%n", subjectNames[i], marks[i], MAX_MARKS_PER_SUBJECT);
        }
        System.out.println("----------------------------------------------");
        System.out.printf("%-25s %d/%d%n", "Total Marks", totalMarks, maxPossible);
        System.out.printf("%-25s %.2f%%%n", "Average Percentage", averagePercentage);
        System.out.printf("%-25s %c (%s)%n", "Grade", grade, gradeRemark(grade));
        System.out.println("==============================================");
    }

    // ---------- Input helpers with validation ----------

    private String readName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    private int readPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value > 0) {
                    return value;
                }
                System.out.println("Please enter a number greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("That's not a valid whole number. Try again.");
            }
        }
    }

    private int readMark(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= 0 && value <= MAX_MARKS_PER_SUBJECT) {
                    return value;
                }
                System.out.println("Marks must be between 0 and " + MAX_MARKS_PER_SUBJECT + ".");
            } catch (NumberFormatException e) {
                System.out.println("That's not a valid whole number. Try again.");
            }
        }
    }
}
