import java.util.Scanner;

public class GradeManagementSystem {

    static final int MAX_STUDENTS = 50;
    static final int SUBJECTS = 5;

    static String[] names = new String[MAX_STUDENTS];
    static double[][] marks = new double[MAX_STUDENTS][SUBJECTS];
    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages & Grades");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = getInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> showGrades();
                case 4 -> System.out.println("👋 Exiting...");
                default -> System.out.println("❌ Invalid choice");
            }
        } while (choice != 4);
    }

    static void addStudent() {
        System.out.print("Enter Student Name: ");
        names[count] = sc.nextLine();

        String[] subjects = {"Math", "Science", "English", "History", "Computer"};

        for (int i = 0; i < SUBJECTS; i++) {
            System.out.print(subjects[i] + ": ");
            marks[count][i] = getMark();
        }

        count++;
        System.out.println("✅ Student marks added");
    }

    static void viewStudents() {
        if (count == 0) {
            System.out.println("⚠ No data available");
            return;
        }

        System.out.println("\nName\t\tAverage");
        System.out.println("---------------------");

        for (int i = 0; i < count; i++) {
            System.out.println(names[i] + "\t\t" + average(i));
        }
    }

    static void showGrades() {
        for (int i = 0; i < count; i++) {
            double avg = average(i);
            System.out.println(names[i] + " → Avg: " + avg + " Grade: " + grade(avg));
        }
    }

    static double average(int i) {
        double sum = 0;
        for (int j = 0; j < SUBJECTS; j++)
            sum += marks[i][j];
        return sum / SUBJECTS;
    }

    static String grade(double avg) {
        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }

    static int getInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter number only: ");
            sc.next();
        }
        int n = sc.nextInt();
        sc.nextLine();
        return n;
    }

    static double getMark() {
        while (true) {
            try {
                double m = sc.nextDouble();
                sc.nextLine();
                if (m >= 0 && m <= 100) return m;
                System.out.print("Enter marks 0–100: ");
            } catch (Exception e) {
                System.out.print("Enter valid number: ");
                sc.nextLine();
            }
        }
    }
}
