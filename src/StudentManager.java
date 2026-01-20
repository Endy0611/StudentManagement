import java.io.*;
import java.util.*;

public class StudentManager {
    private Map<String, Student> students;
    private double passingGrade = 60.0;

    public StudentManager() {
        students = new HashMap<>();
    }

    public void addStudent(String id, String name) {
        if (students.containsKey(id)) {
            throw new RuntimeException("Student ID already exists");
        }
        students.put(id, new Student(id, name));
    }

    public void addGrade(String studentId, String subject, double grade) {
        Student student = students.get(studentId);
        if (student == null) {
            throw new RuntimeException("Student not found");
        }
        if (grade < 0 || grade > 100) {
            throw new RuntimeException("Grade must be between 0 and 100");
        }
        student.addGrade(subject, grade);
    }

    public Student getStudent(String id) {
        return students.get(id);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    public Student findTopStudent(String subject) {
        Student topStudent = null;
        double highestGrade = -1;

        for (Student student : students.values()) {
            Double grade = student.getGradeFor(subject);
            if (grade != null && grade > highestGrade) {
                highestGrade = grade;
                topStudent = student;
            }
        }
        return topStudent;
    }

    public List<Student> getFailingStudents() {
        List<Student> failing = new ArrayList<>();
        for (Student student : students.values()) {
            if (student.getAverage() < passingGrade) {
                failing.add(student);
            }
        }
        return failing;
    }

    public Map<String, Double> getStats() {
        Map<String, Double> stats = new HashMap<>();

        if (students.isEmpty()) {
            stats.put("highest", 0.0);
            stats.put("lowest", 0.0);
            stats.put("total", 0.0);
            return stats;
        }

        double highest = 0;
        double lowest = 100;

        for (Student student : students.values()) {
            double avg = student.getAverage();
            if (avg > highest) highest = avg;
            if (avg < lowest) lowest = avg;
        }

        stats.put("highest", highest);
        stats.put("lowest", lowest);
        stats.put("total", (double) students.size());
        return stats;
    }

    public void importFromCSV(String csvData) {
        String[] lines = csvData.split("\n");

        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split(",");
            if (parts.length < 2) continue;

            String id = parts[0].trim();
            String name = parts[1].trim();

            if (!students.containsKey(id)) {
                addStudent(id, name);
            }

            // add grades (subject, grade pairs)
            for (int i = 2; i < parts.length - 1; i += 2) {
                String subject = parts[i].trim();
                double grade = Double.parseDouble(parts[i + 1].trim());
                addGrade(id, subject, grade);
            }
        }
    }

    public void exportToCSV(String filename) throws IOException {
        PrintWriter writer = new PrintWriter(new FileWriter(filename));

        writer.println("StudentID,Name,Subjects,Grades");

        for (Student student : students.values()) {
            writer.print(student.getStudentId() + ",");
            writer.print(student.getName());

            for (Map.Entry<String, Double> entry : student.getGrades().entrySet()) {
                writer.print("," + entry.getKey());
                writer.print("," + entry.getValue());
            }
            writer.println();
        }

        writer.close();
    }
}