import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class StudentGradeManager {

    
    static class Student {
        String name;
        double score;

        Student(String name, double score) {
            this.name = name;
            this.score = score;
        }
    }

    private final List<Student> students = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        StudentGradeManager manager = new StudentGradeManager();
        manager.run();
    }

    private void run() {
        boolean running = true;
        System.out.println("=== Student Grade Management System ===");

        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> showStatistics();
                case 4 -> showSummaryReport();
                case 5 -> removeStudent();
                case 6 -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid option. Please choose 1-6.\n");
            }
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("--------------------------------------");
        System.out.println("1. Add student grade");
        System.out.println("2. View all students");
        System.out.println("3. Calculate average / highest / lowest");
        System.out.println("4. Display summary report");
        System.out.println("5. Remove a student");
        System.out.println("6. Exit");
        System.out.println("--------------------------------------");
    }

    private void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.\n");
            return;
        }

        double score = readScore("Enter score (0-100): ");
        students.add(new Student(name, score));
        System.out.println(name + "'s grade added successfully.\n");
    }

    private void removeStudent() {
        if (students.isEmpty()) {
            System.out.println("No students to remove.\n");
            return;
        }
        viewAllStudents();
        int index = readInt("Enter the number of the student to remove: ") - 1;

        if (index >= 0 && index < students.size()) {
            Student removed = students.remove(index);
            System.out.println("Removed " + removed.name + ".\n");
        } else {
            System.out.println("Invalid selection.\n");
        }
    }

    private void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records yet.\n");
            return;
        }

        System.out.println("\n--- Student List ---");
        System.out.printf("%-4s %-20s %-10s%n", "No.", "Name", "Score");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.printf("%-4d %-20s %-10.2f%n", i + 1, s.name, s.score);
        }
        System.out.println();
    }

    private void showStatistics() {
        if (students.isEmpty()) {
            System.out.println("No student records yet. Add some grades first.\n");
            return;
        }

        double average = calculateAverage();
        Student highest = findHighest();
        Student lowest = findLowest();

        System.out.println("\n--- Statistics ---");
        System.out.printf("Average score : %.2f%n", average);
        System.out.printf("Highest score : %.2f (%s)%n", highest.score, highest.name);
        System.out.printf("Lowest score  : %.2f (%s)%n", lowest.score, lowest.name);
        System.out.println();
    }

    private void showSummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No student records yet. Add some grades first.\n");
            return;
        }

        double average = calculateAverage();
        Student highest = findHighest();
        Student lowest = findLowest();

        System.out.println("\n========== SUMMARY REPORT ==========");
        System.out.printf("Total students : %d%n", students.size());
        System.out.println("-------------------------------------");
        System.out.printf("%-20s %-10s %-10s%n", "Name", "Score", "Grade");
        for (Student s : students) {
            System.out.printf("%-20s %-10.2f %-10s%n", s.name, s.score, letterGrade(s.score));
        }
        System.out.println("-------------------------------------");
        System.out.printf("Average score  : %.2f%n", average);
        System.out.printf("Highest score  : %.2f (%s)%n", highest.score, highest.name);
        System.out.printf("Lowest score   : %.2f (%s)%n", lowest.score, lowest.name);
        System.out.println("=====================================\n");
    }

    private double calculateAverage() {
        double sum = 0;
        for (Student s : students) {
            sum += s.score;
        }
        return sum / students.size();
    }

    private Student findHighest() {
        Student highest = students.get(0);
        for (Student s : students) {
            if (s.score > highest.score) {
                highest = s;
            }
        }
        return highest;
    }

    private Student findLowest() {
        Student lowest = students.get(0);
        for (Student s : students) {
            if (s.score < lowest.score) {
                lowest = s;
            }
        }
        return lowest;
    }

    private String letterGrade(double score) {
        if (score >= 90) return "A";
        if (score >= 80) return "B";
        if (score >= 70) return "C";
        if (score >= 60) return "D";
        return "F";
    }

    // ---- Input helpers with validation ----

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private double readScore(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value < 0 || value > 100) {
                    System.out.println("Score must be between 0 and 100.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}