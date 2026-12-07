
import java.util.ArrayList;
import java.util.Scanner;

// Student class stores student details and marks
class Student {

    private String name;
    private int[] marks;

    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int[] getMarks() {
        return marks;
    }

    public void setMarks(int[] marks) {
        this.marks = marks;
    }

    // Calculate total marks
    public int calculateTotal() {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    // Calculate average marks
    public double calculateAverage() {
        return (double) calculateTotal() / marks.length;
    }

    // Find highest subject mark
    public int getHighestMark() {
        int highest = marks[0];

        for (int mark : marks) {
            if (mark > highest) {
                highest = mark;
            }
        }

        return highest;
    }

    // Find lowest subject mark
    public int getLowestMark() {
        int lowest = marks[0];

        for (int mark : marks) {
            if (mark < lowest) {
                lowest = mark;
            }
        }

        return lowest;
    }

    // Display student information
    public void displayDetails() {
        System.out.println("\nStudent Name: " + name);
        System.out.print("Marks: ");

        for (int mark : marks) {
            System.out.print(mark + " ");
        }

        System.out.println("\nTotal: " + calculateTotal());
        System.out.printf("Average: %.2f%n", calculateAverage());
        System.out.println("Highest Mark: " + getHighestMark());
        System.out.println("Lowest Mark: " + getLowestMark());
    }
}

// Main application
public class StudentGradeTracker {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Student> students = new ArrayList<>();

    static int numberOfSubjects;

    // Get valid integer input
    public static int getInteger(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Get valid student marks
    public static int[] getMarks() {

        int[] marks = new int[numberOfSubjects];

        for (int i = 0; i < numberOfSubjects; i++) {

            while (true) {
                int mark = getInteger(
                        "Enter mark for Subject " + (i + 1) + ": "
                );

                if (mark >= 0 && mark <= 100) {
                    marks[i] = mark;
                    break;
                }

                System.out.println(
                        "Invalid mark! Enter marks between 0 and 100."
                );
            }
        }

        return marks;
    }

    // Add a new student
    public static void addStudent() {

        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Student name cannot be empty.");
            return;
        }

        int[] marks = getMarks();

        students.add(new Student(name, marks));

        System.out.println("Student added successfully!");
    }

    // Display all students
    public static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n========== STUDENT RECORDS ==========");

        for (Student student : students) {
            student.displayDetails();
            System.out.println("-------------------------------------");
        }
    }

    // Find student by name
    public static Student findStudent(String name) {

        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                return student;
            }
        }

        return null;
    }

    // Update student marks
    public static void updateStudent() {

        System.out.print("Enter student name to update: ");
        String name = sc.nextLine().trim();

        Student student = findStudent(name);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Enter the updated marks:");

        int[] newMarks = getMarks();

        student.setMarks(newMarks);

        System.out.println("Student marks updated successfully!");
    }

    // Delete student record
    public static void deleteStudent() {

        System.out.print("Enter student name to delete: ");
        String name = sc.nextLine().trim();

        Student student = findStudent(name);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(student);

        System.out.println("Student record deleted successfully!");
    }

    // Generate complete summary report
    public static void generateReport() {

        if (students.isEmpty()) {
            System.out.println("No records available for report.");
            return;
        }

        int highestMark = -1;
        int lowestMark = 101;

        double totalAverage = 0;

        Student topStudent = null;

        System.out.println("\n========== SUMMARY REPORT ==========");

        for (Student student : students) {

            student.displayDetails();

            totalAverage += student.calculateAverage();

            if (student.getHighestMark() > highestMark) {
                highestMark = student.getHighestMark();
            }

            if (student.getLowestMark() < lowestMark) {
                lowestMark = student.getLowestMark();
            }

            if (topStudent == null ||
                    student.calculateAverage() > topStudent.calculateAverage()) {
                topStudent = student;
            }
        }

        double classAverage = totalAverage / students.size();

        System.out.println("\n========== CLASS SUMMARY ==========");
        System.out.println("Total Students: " + students.size());

        System.out.printf("Class Average: %.2f%n", classAverage);

        System.out.println("Highest Individual Score: " + highestMark);
        System.out.println("Lowest Individual Score: " + lowestMark);

        System.out.println("Top Performing Student: "
                + topStudent.getName());

        System.out.printf("Top Student Average: %.2f%n",
                topStudent.calculateAverage());

        System.out.println("===================================");
    }

    // Main menu
    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("      STUDENT GRADE TRACKER");
        System.out.println("==================================");

        while (true) {
            numberOfSubjects = getInteger(
                    "Enter number of subjects: "
            );

            if (numberOfSubjects > 0) {
                break;
            }

            System.out.println("Enter at least one subject.");
        }

        while (true) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Generate Summary Report");
            System.out.println("6. Exit");

            int choice = getInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    updateStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    generateReport();
                    break;

                case 6:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

