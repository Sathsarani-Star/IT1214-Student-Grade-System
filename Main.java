import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== Student Grade Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Calculate Average Marks");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    calculateAverage();
                    break;

                case 5:
                    System.out.println("Program Ended.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    public static void addStudent() {

        System.out.print("Enter Student ID: ");
        String id = sc.next();

        System.out.print("Enter Student Name: ");
        String name = sc.next();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        Student student = new Student(id, name, marks);

        students.add(student);
// final update
        System.out.println("Student Added Successfully!");
    }

    public static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No Student Records Found.");
            return;
        }

        System.out.println("\n--- Student Records ---");

        for (Student s : students) {
            s.displayStudent();
        }
    }

    public static void searchStudent() {

        System.out.print("Enter Student ID to Search: ");
        String searchId = sc.next();

        boolean found = false;

        for (Student s : students) {

            if (s.getStudentId().equals(searchId)) {
                System.out.println("\nStudent Found:");
                s.displayStudent();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found.");
        }
    }

    public static void calculateAverage() {

        if (students.isEmpty()) {
            System.out.println("No Student Records Available.");
            return;
        }

        double total = 0;

        for (Student s : students) {
            total += s.getMarks();
        }

        double average = total / students.size();

        System.out.println("Average Marks = " + average);
    }
}