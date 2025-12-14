import java.util.*;
import java.io.*;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.txt";

    public StudentManager() {
        loadFromFile();
    }

    public void addStudent(Student student) {
        students.add(student);
        saveToFile();
    }

    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        for (Student s : students) {
            s.display();
        }
    }

    public Student searchStudent(String id) {
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public boolean updateStudent(String id, int age, double grade, String contact) {
        Student s = searchStudent(id);
        if (s != null) {
            students.remove(s);
            students.add(new Student(id, s.getName(), age, grade, contact));
            saveToFile();
            return true;
        }
        return false;
    }

    // 🔹 FILE SAVE
    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                pw.println(s.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    // 🔹 FILE LOAD
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                students.add(Student.fromFileString(sc.nextLine()));
            }
        } catch (Exception e) {
            System.out.println("Error loading data!");
        }
    }
}
