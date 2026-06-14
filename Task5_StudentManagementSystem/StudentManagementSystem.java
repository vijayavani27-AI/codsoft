import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * CODSOFT Java Development Internship - Task 5: STUDENT MANAGEMENT SYSTEM
 *
 * Manages the collection of {@link Student} records and persists them to a file.
 * Provides add, remove, search, edit and list operations, and loads/saves the data
 * to a CSV file so records survive between runs.
 */
public class StudentManagementSystem {

    private final List<Student> students;
    private final Path dataFile;

    public StudentManagementSystem(String dataFilePath) {
        this.students = new ArrayList<>();
        this.dataFile = Paths.get(dataFilePath);
        load();
    }

    /**
     * Adds a student. Roll numbers must be unique.
     *
     * @return true if added, false if the roll number already exists
     */
    public boolean addStudent(Student student) {
        if (findByRoll(student.getRollNumber()).isPresent()) {
            return false;
        }
        students.add(student);
        save();
        return true;
    }

    /**
     * Removes the student with the given roll number.
     *
     * @return true if a student was removed
     */
    public boolean removeStudent(int rollNumber) {
        boolean removed = students.removeIf(s -> s.getRollNumber() == rollNumber);
        if (removed) {
            save();
        }
        return removed;
    }

    /**
     * Finds a student by roll number.
     */
    public Optional<Student> findByRoll(int rollNumber) {
        return students.stream()
                .filter(s -> s.getRollNumber() == rollNumber)
                .findFirst();
    }

    /**
     * Searches students whose name contains the query (case-insensitive).
     */
    public List<Student> searchByName(String query) {
        String lower = query.toLowerCase();
        List<Student> matches = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(lower)) {
                matches.add(s);
            }
        }
        return matches;
    }

    /**
     * Updates an existing student's name and/or grade.
     *
     * @return true if the student existed and was updated
     */
    public boolean editStudent(int rollNumber, String newName, String newGrade) {
        Optional<Student> existing = findByRoll(rollNumber);
        if (existing.isEmpty()) {
            return false;
        }
        Student s = existing.get();
        if (newName != null && !newName.isBlank()) {
            s.setName(newName);
        }
        if (newGrade != null && !newGrade.isBlank()) {
            s.setGrade(newGrade);
        }
        save();
        return true;
    }

    /**
     * Returns an unmodifiable snapshot of all students.
     */
    public List<Student> getAllStudents() {
        return List.copyOf(students);
    }

    // ---------- Persistence ----------

    /**
     * Loads students from the data file, if it exists.
     */
    private void load() {
        if (!Files.exists(dataFile)) {
            return;
        }
        try {
            List<String> lines = Files.readAllLines(dataFile);
            for (String line : lines) {
                Student s = Student.fromCsv(line);
                if (s != null) {
                    students.add(s);
                }
            }
        } catch (IOException e) {
            System.out.println("Warning: could not read data file: " + e.getMessage());
        }
    }

    /**
     * Writes all students back to the data file.
     */
    private void save() {
        try {
            List<String> lines = new ArrayList<>();
            for (Student s : students) {
                lines.add(s.toCsv());
            }
            Files.write(dataFile, lines);
        } catch (IOException e) {
            System.out.println("Warning: could not save data file: " + e.getMessage());
        }
    }
}
