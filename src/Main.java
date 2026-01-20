import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            System.out.print("Choose option: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            try {
                handleChoice(choice);
            } catch (Exception e) {
                System.out.println("\nError: " + e.getMessage());
            }
        } while (choice != 0);

        System.out.println("\nGoodbye!");
    }

    private static void showMenu() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   STUDENT GRADE MANAGEMENT SYSTEM      ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║  1. Add Student                        ║");
        System.out.println("║  2. Add/Update Grade                   ║");
        System.out.println("║  3. View Student Report                ║");
        System.out.println("║  4. Find Top Performer                 ║");
        System.out.println("║  5. Class Statistics                   ║");
        System.out.println("║  6. Failing Students                   ║");
        System.out.println("║  7. Import CSV                         ║");
        System.out.println("║  8. Export CSV                         ║");
        System.out.println("║  9. Show All Students                  ║");
        System.out.println("║  0. Exit                               ║");
        System.out.println("╚════════════════════════════════════════╝");
    }

    private static void handleChoice(int choice) {
        switch (choice) {
            case 1:
                addStudent();
                break;
            case 2:
                updateGrade();
                break;
            case 3:
                viewReport();
                break;
            case 4:
                findTop();
                break;
            case 5:
                showStats();
                break;
            case 6:
                showFailing();
                break;
            case 7:
                importCSV();
                break;
            case 8:
                exportCSV();
                break;
            case 9:
                showAll();
                break;
            case 0:
                break;
            default:
                System.out.println("\nInvalid option");
        }
    }

    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        System.out.print("Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();

        manager.addStudent(id, name);
        System.out.println("Student added!");
    }

    private static void updateGrade() {
        System.out.println("\n--- Add Grade ---");
        System.out.print("Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Subject: ");
        String subject = scanner.nextLine();
        System.out.print("Grade (0-100): ");
        double grade = scanner.nextDouble();
        scanner.nextLine();

        manager.addGrade(id, subject, grade);
        System.out.println("Grade added!");
    }

    private static void viewReport() {
        System.out.print("\nStudent ID: ");
        String id = scanner.nextLine();

        Student s = manager.getStudent(id);
        if (s == null) {
            System.out.println("Student not found");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║            STUDENT REPORT                      ║");
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.printf("║ ID: %-42s ║\n", s.getStudentId());
        System.out.printf("║ Name: %-40s ║\n", s.getName());
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.println("║ Subject                          Grade         ║");
        System.out.println("╠════════════════════════════════════════════════╣");

        for (Map.Entry<String, Double> entry : s.getGrades().entrySet()) {
            System.out.printf("║ %-30s %8.2f        ║\n", entry.getKey(), entry.getValue());
        }

        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.printf("║ AVERAGE: %35.2f   ║\n", s.getAverage());
        System.out.println("╚════════════════════════════════════════════════╝");
    }

    private static void findTop() {
        System.out.print("\nSubject: ");
        String subject = scanner.nextLine();

        Student top = manager.findTopStudent(subject);
        if (top == null) {
            System.out.println("No data for this subject");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.printf("║      TOP PERFORMER IN %-24s ║\n", subject.toUpperCase());
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.printf("║ Student: %-38s║\n", top.getName());
        System.out.printf("║ Grade: %40.2f║\n", top.getGradeFor(subject));
        System.out.println("╚════════════════════════════════════════════════╝");
    }

    private static void showStats() {
        Map<String, Double> stats = manager.getStats();

        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║           CLASS STATISTICS                     ║");
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.printf("║ Total Students: %31.0f║\n", stats.get("total"));
        System.out.printf("║ Highest Average: %30.2f║\n", stats.get("highest"));
        System.out.printf("║ Lowest Average: %31.2f║\n", stats.get("lowest"));
        System.out.println("╚════════════════════════════════════════════════╝");
    }

    private static void showFailing() {
        List<Student> failing = manager.getFailingStudents();

        if (failing.isEmpty()) {
            System.out.println("\n✓ No failing students!");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║            STUDENTS BELOW PASSING THRESHOLD (60)               ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║ Student ID      Name                          Average          ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");

        for (Student s : failing) {
            System.out.printf("║ %-15s %-30s %8.2f          ║\n",
                    s.getStudentId(), s.getName(), s.getAverage());
        }
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }

    private static void importCSV() {
        System.out.println("\nPaste CSV data (ID,Name,Subject1,Grade1,...)");
        System.out.println("Type END when done:\n");

        StringBuilder csv = new StringBuilder();
        while (true) {
            String line = scanner.nextLine();
            if (line.equalsIgnoreCase("END")) break;
            csv.append(line).append("\n");
        }

        manager.importFromCSV(csv.toString());
        System.out.println("Data imported!");
    }

    private static void exportCSV() {
        System.out.print("\nFilename: ");
        String filename = scanner.nextLine();

        try {
            manager.exportToCSV(filename);
            System.out.println("Exported to " + filename);
        } catch (Exception e) {
            System.out.println("Export failed: " + e.getMessage());
        }
    }

    private static void showAll() {
        List<Student> all = manager.getAllStudents();

        if (all.isEmpty()) {
            System.out.println("\nNo students found");
            return;
        }

        System.out.println("\n╔═══════════════════════════════════════════════════════════════════╗");
        System.out.println("║                        ALL STUDENTS                               ║");
        System.out.println("╠═══════════════════════════════════════════════════════════════════╣");
        System.out.println("║ Student ID      Name                      Subjects    Average     ║");
        System.out.println("╠═══════════════════════════════════════════════════════════════════╣");

        for (Student s : all) {
            System.out.printf("║ %-15s %-25s %-11d %-10.2f  ║\n",
                    s.getStudentId(), s.getName(),
                    s.getGrades().size(), s.getAverage());
        }
        System.out.println("╚═══════════════════════════════════════════════════════════════════╝");
    }
}