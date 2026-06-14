import java.util.List;
import java.util.Scanner;

/**
 * CODSOFT Java Development Internship - Task 5: STUDENT MANAGEMENT SYSTEM
 *
 * Console-based user interface for the {@link StudentManagementSystem}. Lets the user
 * add, edit, search, remove and list students, with input validation. Data is stored
 * in students.csv in the working directory so it persists across runs.
 */
public class StudentManagementApp {

    private static final String DATA_FILE = "students.csv";

    private final Scanner scanner;
    private final StudentManagementSystem system;

    public StudentManagementApp() {
        this.scanner = new Scanner(System.in);
        this.system = new StudentManagementSystem(DATA_FILE);
    }

    public static void main(String[] args) {
        new StudentManagementApp().run();
    }

    public void run() {
        System.out.println("==============================================");
        System.out.println("         STUDENT MANAGEMENT SYSTEM            ");
        System.out.println("==============================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1: addStudent();      break;
                case 2: editStudent();     break;
                case 3: searchStudent();   break;
                case 4: removeStudent();   break;
                case 5: displayAll();      break;
                case 6:
                    running = false;
                    System.out.println("Exiting. All data has been saved. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-6.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n---------------- MENU ----------------");
        System.out.println("1. Add a new student");
        System.out.println("2. Edit an existing student");
        System.out.println("3. Search for a student");
        System.out.println("4. Remove a student");
        System.out.println("5. Display all students");
        System.out.println("6. Exit");
        System.out.println("--------------------------------------");
    }

    private void addStudent() {
        String name = readNonEmpty("Enter student name: ");
        int roll = readInt("Enter roll number: ");
        String grade = readNonEmpty("Enter grade: ");

        boolean added = system.addStudent(new Student(name, roll, grade));
        if (added) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("A student with roll number " + roll + " already exists.");
        }
    }

    private void editStudent() {
        int roll = readInt("Enter roll number of the student to edit: ");
        if (system.findByRoll(roll).isEmpty()) {
            System.out.println("No student found with roll number " + roll + ".");
            return;
        }
        System.out.println("Leave a field blank to keep the current value.");
        System.out.print("Enter new name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter new grade: ");
        String grade = scanner.nextLine().trim();

        boolean updated = system.editStudent(roll, name, grade);
        System.out.println(updated ? "Student updated successfully." : "Update failed.");
    }

    private void searchStudent() {
        System.out.print("Enter name (or part of it) to search: ");
        String query = scanner.nextLine().trim();
        List<Student> matches = system.searchByName(query);
        if (matches.isEmpty()) {
            System.out.println("No matching students found.");
        } else {
            System.out.println("\nFound " + matches.size() + " match(es):");
            matches.forEach(System.out::println);
        }
    }

    private void removeStudent() {
        int roll = readInt("Enter roll number of the student to remove: ");
        boolean removed = system.removeStudent(roll);
        System.out.println(removed
                ? "Student removed successfully."
                : "No student found with roll number " + roll + ".");
    }

    private void displayAll() {
        List<Student> all = system.getAllStudents();
        System.out.println("\n--------- ALL STUDENTS (" + all.size() + ") ---------");
        if (all.isEmpty()) {
            System.out.println("No students on record.");
        } else {
            all.forEach(System.out::println);
        }
        System.out.println("------------------------------------");
    }

    // ---------- Input helpers with validation ----------

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}
