import java.util.Scanner;

public class StudentInformationSystem {

    static Scanner sc = new Scanner(System.in);
    static StudentManager manager = new StudentManager();

    public static void main(String[] args) {

        int choice;
        do {
            System.out.println("\n=== STUDENT INFORMATION SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> manager.viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    static void addStudent() {
        System.out.print("ID: ");
        String id = sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Age: ");
        int age = sc.nextInt();
        System.out.print("Grade: ");
        double grade = sc.nextDouble();
        sc.nextLine();
        System.out.print("Contact: ");
        String contact = sc.nextLine();

        if (!ValidationUtils.validAge(age) ||
                !ValidationUtils.validGrade(grade) ||
                !ValidationUtils.validContact(contact)) {
            System.out.println("Invalid data!");
            return;
        }

        manager.addStudent(new Student(id, name, age, grade, contact));
        System.out.println("Student added!");
    }

    static void searchStudent() {
        System.out.print("Enter ID: ");
        Student s = manager.searchStudent(sc.nextLine());
        if (s != null) s.display();
        else System.out.println("Student not found!");
    }

    static void updateStudent() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();
        System.out.print("New Age: ");
        int age = sc.nextInt();
        System.out.print("New Grade: ");
        double grade = sc.nextDouble();
        sc.nextLine();
        System.out.print("New Contact: ");
        String contact = sc.nextLine();

        if (manager.updateStudent(id, age, grade, contact))
            System.out.println("Updated!");
        else
            System.out.println("Student not found!");
    }
}
