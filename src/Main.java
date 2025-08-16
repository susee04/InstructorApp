import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Subject s1 = new Subject("Java Fundamentals");
        Subject s2 = new Subject("OOP Concepts");

        Teacher teacher = new Teacher("Dr. Susee", Arrays.asList(s1, s2));
        teacher.viewSubjectsTaught();
    }
}
