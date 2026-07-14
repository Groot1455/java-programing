import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    private final String FILE_NAME = "students.txt";

    public StudentManagementSystem() {
        loadFromFile();
    }

    public void start() {
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Edit Student");
            System.out.println("5. Remove Student");
            System.out.println("6. Save Data");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter again: ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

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
                    editStudent();
                    break;
                case 5:
                    removeStudent();
                    break;
                case 6:
                    saveToFile();
                    break;
                case 7:
                    saveToFile();
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 7);
    }

    private void addStudent() {
        System.out.print("Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Grade: ");
        String grade = sc.nextLine();

        students.add(new Student(roll, name, grade));

        System.out.println("Student Added Successfully.");
    }

    private void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.printf("%-10s %-20s %-10s%n", "Roll No", "Name", "Grade");

        System.out.println("---------------------------------------------");

        for (Student s : students) {
            System.out.println(s);
        }
    }

    private void searchStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.getRollNo() == roll) {
                System.out.println("\nStudent Found");

                System.out.printf(
                    "%-10s %-20s %-10s%n",
                    "Roll No",
                    "Name",
                    "Grade"
                );

                System.out.println(s);

                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    private void editStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.getRollNo() == roll) {
                System.out.print("New Name: ");
                s.setName(sc.nextLine());

                System.out.print("New Grade: ");
                s.setGrade(sc.nextLine());

                System.out.println("Student Updated.");

                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    private void removeStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.getRollNo() == roll) {
                students.remove(s);

                System.out.println("Student Removed.");

                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    private void saveToFile() {
        try (
            BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_NAME)
            )
        ) {
            for (Student s : students) {
                writer.write(
                    s.getRollNo() + "," + s.getName() + "," + s.getGrade()
                );

                writer.newLine();
            }

            System.out.println("Data Saved.");
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    private void loadFromFile() {
        File file = new File(FILE_NAME);

        if (!file.exists()) return;

        try (
            BufferedReader reader = new BufferedReader(
                new FileReader(FILE_NAME)
            )
        ) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                students.add(
                    new Student(Integer.parseInt(data[0]), data[1], data[2])
                );
            }
        } catch (IOException e) {
            System.out.println("Error loading file.");
        }
    }
}
