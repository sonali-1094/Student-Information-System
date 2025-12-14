public class ValidationUtils {

    public static boolean validAge(int age) {
        return age > 0 && age <= 100;
    }

    public static boolean validGrade(double grade) {
        return grade >= 0 && grade <= 100;
    }

    public static boolean validContact(String contact) {
        return contact.matches("\\d{10}");
    }
}
