
import java.util.*;
import java.io.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    static final String FILE_NAME = "students.dat";

    static final String[] SUBJECTS = {
        "Java", "Mathematics", "English",
        "Chemistry", "Physics"
    };

    // Student class
    static class Student implements Serializable {

        private static final long serialVersionUID = 1L;

        String name;
        String rollNo;
        int[] marks = new int[5];

        Student(String name, String rollNo, int[] marks) {
            this.name = name;
            this.rollNo = rollNo;
            this.marks = marks;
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

            if (p >= 90) return "A+";
            else if (p >= 80) return "A";
            else if (p >= 70) return "B";
            else if (p >= 60) return "C";
            else if (p >= 50) return "D";
            else return "F";
        }

        void display() {
            System.out.println("\n------------------------------");
            System.out.println("Name       : " + name);
            System.out.println("Roll Number: " + rollNo);

            for (int i = 0; i < 5; i++) {
                System.out.println(
                    SUBJECTS[i] + " : " + marks[i]
                );
            }

            System.out.println("Total      : " + total() + "/500");
            System.out.printf("Percentage : %.2f%%\n", percentage());
            System.out.println("Grade      : " + grade());
            System.out.println("------------------------------");
        }
    }

    // Read and validate integer input
    static int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(sc.nextLine());

                if (value < 0 || value > 100) {
                    System.out.print("Enter marks between 0 and 100: ");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number: ");
            }
        }
    }

    // Find student using roll number
    static Student findStudent(String roll) {
        for (Student s : students) {
            if (s.rollNo.equalsIgnoreCase(roll)) {
                return s;
            }
        }
        return null;
    }

    // Register student
    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter roll number: ");
        String roll = sc.nextLine().trim();

        if (roll.isEmpty() || findStudent(roll) != null) {
            System.out.println("Invalid or duplicate roll number.");
            return;
        }

        int[] marks = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter " + SUBJECTS[i] + " marks: ");
            marks[i] = readInt();
        }

        students.add(new Student(name, roll, marks));

        System.out.println("Student registered successfully!");
    }

    // Display all students
    static void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // Search student
    static void searchStudent() {
        System.out.print("Enter roll number to search: ");
        String roll = sc.nextLine();

        Student s = findStudent(roll);

        if (s != null) {
            s.display();
        } else {
            System.out.println("Student not found.");
        }
    }

    // Update marks
    static void updateMarks() {
        System.out.print("Enter roll number: ");
        String roll = sc.nextLine();

        Student s = findStudent(roll);

        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter new " + SUBJECTS[i] + " marks: ");
            s.marks[i] = readInt();
        }

        System.out.println("Marks updated successfully!");
    }

    // Delete student
    static void deleteStudent() {
        System.out.print("Enter roll number to delete: ");
        String roll = sc.nextLine();

        Student s = findStudent(roll);

        if (s != null) {
            students.remove(s);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Display class topper
    static void displayTopper() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        Student topper = students.get(0);

        for (Student s : students) {
            if (s.total() > topper.total()) {
                topper = s;
            }
        }

        System.out.println("\nCLASS TOPPER");
        topper.display();
    }

    // Calculate class average
    static void classAverage() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        double sum = 0;

        for (Student s : students) {
            sum += s.percentage();
        }

        System.out.printf(
            "Class Average: %.2f%%\n",
            sum / students.size()
        );
    }

    // Save records to file
    static void saveData() {
        try (ObjectOutputStream out =
                 new ObjectOutputStream(
                     new FileOutputStream(FILE_NAME))) {

            out.writeObject(students);
            System.out.println("Records saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving records: " + e.getMessage());
        }
    }

    // Load records from file
    @SuppressWarnings("unchecked")
    static void loadData() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream in =
                 new ObjectInputStream(
                     new FileInputStream(file))) {

            students = (ArrayList<Student>) in.readObject();
            System.out.println("Previous records loaded successfully!");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load previous records.");
        }
    }

    // Main method
    public static void main(String[] args) {

        loadData();

        int choice=0;

        do {
            System.out.println("\n===== STUDENT GRADE CALCULATOR =====");
            System.out.println("1. Register Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Display Class Topper");
            System.out.println("7. Calculate Class Average");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid option.");
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayAll();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateMarks();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    displayTopper();
                    break;

                case 7:
                    classAverage();
                    break;

                case 8:
                    saveData();
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
