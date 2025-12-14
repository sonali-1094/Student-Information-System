public class Student {

    private String studentId;
    private String name;
    private int age;
    private double grade;
    private String contact;

    public Student(String studentId, String name, int age, double grade, String contact) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.contact = contact;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getGrade() { return grade; }
    public String getContact() { return contact; }

    public String toFileString() {
        return studentId + "," + name + "," + age + "," + grade + "," + contact;
    }

    public static Student fromFileString(String line) {
        String[] data = line.split(",");
        return new Student(
                data[0],
                data[1],
                Integer.parseInt(data[2]),
                Double.parseDouble(data[3]),
                data[4]
        );
    }

    public void display() {
        System.out.println(studentId + " | " + name + " | " + age + " | " + grade + " | " + contact);
    }
}
