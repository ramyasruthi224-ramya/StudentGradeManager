import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Student Grade Manager (console application).
 * Compile: javac GradeManager.java
 * Run:     java GradeManager
 * Test:    java GradeManager < sample_input.txt
 */
public class GradeManager {
    static final int SUBJECTS = 5;

    static class Student {
        private final String name;
        private final int rollNumber;
        private final int[] marks;

        Student(String name, int rollNumber, int[] marks) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.marks = marks.clone();
        }

        String getName() {
            return name;
        }

        int getRollNumber() {
            return rollNumber;
        }

        int total() {
            int sum = 0;
            for (int mark : marks) {
                sum += mark;
            }
            return sum;
        }

        double percentage() {
            return total() / 5.0;
        }

        String grade() {
            double p = percentage();
            if (p >= 90) return "A";
            if (p >= 75) return "B";
            if (p >= 60) return "C";
            if (p >= 40) return "D";
            return "F";
        }

        String marksText() {
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < marks.length; i++) {
                if (i > 0) result.append(", ");
                result.append(marks[i]);
            }
            return result.toString();
        }
    }

    /** Reads a whole number in the inclusive range min..max. */
    static int readInt(Scanner in, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            try {
                int number = Integer.parseInt(line);
                if (number < min || number > max) {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                } else {
                    return number;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    static void printHeader() {
        System.out.printf("%-7s %-22s %-25s %7s %11s %6s%n",
                "Roll", "Name", "Marks", "Total", "Percentage", "Grade");
        System.out.println("-----------------------------------------------------------------------------------------------");
    }

    static void printStudent(Student student) {
        System.out.printf("%-7d %-22s %-25s %7d %10.2f%% %6s%n",
                student.getRollNumber(), student.getName(), student.marksText(),
                student.total(), student.percentage(), student.grade());
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        int count = readInt(in, "How many students? ", 1, 100);

        for (int i = 1; i <= count; i++) {
            System.out.print("Name of student " + i + ": ");
            String name = in.nextLine().trim();
            while (name.isEmpty()) {
                System.out.print("Name cannot be empty. Enter name of student " + i + ": ");
                name = in.nextLine().trim();
            }

            int roll = readInt(in, "Roll number: ", 1, 99999);
            int[] marks = new int[SUBJECTS];
            for (int s = 0; s < SUBJECTS; s++) {
                marks[s] = readInt(in, "Marks in subject " + (s + 1) + " (0-100): ", 0, 100);
            }
            students.add(new Student(name, roll, marks));
        }

        System.out.println("\nSTUDENT GRADE REPORT");
        printHeader();
        for (Student student : students) {
            printStudent(student);
        }

        Student topper = students.get(0);
        for (Student student : students) {
            if (student.total() > topper.total()) {
                topper = student;
            }
        }
        System.out.println("\nClass topper: " + topper.getName() + " (roll "
                + topper.getRollNumber() + ") with " + topper.total() + " / 500.");

        while (true) {
            int searchRoll = readInt(in, "\nRoll number to search (0 to quit): ", 0, 99999);
            if (searchRoll == 0) {
                break;
            }

            Student found = null;
            for (Student student : students) {
                if (student.getRollNumber() == searchRoll) {
                    found = student;
                    break;
                }
            }

            if (found != null) {
                System.out.println("Student found:");
                printHeader();
                printStudent(found);
            } else {
                System.out.println("No student with roll number " + searchRoll + ".");
            }
        }

        System.out.println("Thank you for using Student Grade Manager!");
        in.close();
    }
}