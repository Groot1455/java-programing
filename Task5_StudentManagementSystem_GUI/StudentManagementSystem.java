import java.io.*;
import java.util.ArrayList;

public class StudentManagementSystem {

    private final ArrayList<Student> students;
    private static final String FILE_NAME = "students.txt";

    public StudentManagementSystem() {
        students = new ArrayList<>();
        loadStudents();
    }

    // Add Student
    public boolean addStudent(Student student) {
        if (searchStudent(student.getRollNo()) != null) {
            return false;
        }

        students.add(student);
        saveStudents();

        return true;
    }

    // Delete Student
    public boolean deleteStudent(int rollNo) {
        Student student = searchStudent(rollNo);

        if (student == null) return false;

        students.remove(student);
        saveStudents();

        return true;
    }

    // Update Student
    public boolean updateStudent(int rollNo, String name, String grade) {
        Student student = searchStudent(rollNo);

        if (student == null) return false;

        student.setName(name);
        student.setGrade(grade);

        saveStudents();

        return true;
    }

    // Search Student
    public Student searchStudent(int rollNo) {
        for (Student student : students) {
            if (student.getRollNo() == rollNo) {
                return student;
            }
        }

        return null;
    }

    // Return all students
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    // Save students to file
    private void saveStudents() {
        try (
            BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_NAME)
            )
        ) {
            for (Student student : students) {
                writer.write(student.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    // Load students from file
    private void loadStudents() {
        File file = new File(FILE_NAME);

        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length == 3) {
                    students.add(
                        new Student(Integer.parseInt(data[0]), data[1], data[2])
                    );
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading data.");
        }
    }
}
