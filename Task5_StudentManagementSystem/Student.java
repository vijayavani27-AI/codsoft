/**
 * CODSOFT Java Development Internship - Task 5: STUDENT MANAGEMENT SYSTEM
 *
 * Represents an individual student record.
 */
public class Student {

    private String name;
    private int rollNumber;
    private String grade;

    public Student(String name, int rollNumber, String grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    /**
     * Serializes this student to a single CSV line for file storage.
     * Commas inside fields are escaped so they survive a round trip.
     */
    public String toCsv() {
        return escape(name) + "," + rollNumber + "," + escape(grade);
    }

    /**
     * Reconstructs a Student from a CSV line produced by {@link #toCsv()}.
     *
     * @return the parsed Student, or null if the line is malformed
     */
    public static Student fromCsv(String line) {
        if (line == null || line.isBlank()) {
            return null;
        }
        String[] parts = splitCsv(line);
        if (parts.length != 3) {
            return null;
        }
        try {
            String name = unescape(parts[0]);
            int roll = Integer.parseInt(parts[1].trim());
            String grade = unescape(parts[2]);
            return new Student(name, roll, grade);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace(",", "\\,");
    }

    private static String unescape(String value) {
        return value.replace("\\,", ",").replace("\\\\", "\\");
    }

    /**
     * Splits a CSV line on unescaped commas.
     */
    private static String[] splitCsv(String line) {
        java.util.List<String> fields = new java.util.ArrayList<>();
        StringBuilder current = new StringBuilder();
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '\\' && i + 1 < line.length()) {
                current.append(c).append(line.charAt(i + 1));
                i++;
            } else if (c == ',') {
                fields.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        fields.add(current.toString());
        return fields.toArray(new String[0]);
    }

    @Override
    public String toString() {
        return String.format("Roll No: %-6d | Name: %-20s | Grade: %s",
                rollNumber, name, grade);
    }
}
