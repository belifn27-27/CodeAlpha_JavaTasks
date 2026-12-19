import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    static class Student {
        String name;
        double score;

        Student(String name, double score) {
            this.name = name;
            this.score = score;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Number of students: ");
        int count = scanner.nextInt();
        scanner.nextLine();

        if (count <= 0) {
            System.out.println("No entered students.");
            scanner.close();
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.print("Student " + (i + 1) + " name: ");
            String name = scanner.nextLine();

            System.out.print("Student " + (i + 1) + " score: ");
            double score = scanner.nextDouble();
            scanner.nextLine();

            students.add(new Student(name, score));
        }

        double sum = 0;
        double highest = students.get(0).score;
        double lowest = students.get(0).score;

        for (Student s : students) {
            sum += s.score;
            if (s.score > highest) {
                highest = s.score;
            }
            if (s.score < lowest) {
                lowest = s.score;
            }
        }

        double average = sum / students.size();

        System.out.println("\nSummary report");
        for (Student s: students) {
            System.out.println(s.name + ": " + s.score);
        }
        System.out.println("Average: " + average);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);

        scanner.close();
    }
}

