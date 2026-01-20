import lombok.Data;
import java.util.HashMap;
import java.util.Map;

@Data
public class Student {
    private String studentId;
    private String name;
    private Map<String, Double> grades;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.grades = new HashMap<>();
    }

    public void addGrade(String subject, double grade) {
        grades.put(subject, grade);
    }

    public double getAverage() {
        if (grades.isEmpty()) {
            return 0.0;
        }

        double sum = 0;
        for (double grade : grades.values()) {
            sum += grade;
        }
        return sum / grades.size();
    }

    public Double getGradeFor(String subject) {
        return grades.get(subject);
    }
}