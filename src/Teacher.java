import java.util.List;

public class Teacher {
    private String name;
    private List<Subject> subjectsTaught;

    // Constructor
    public Teacher(String name, List<Subject> subjectsTaught) {
        this.name = name;
        this.subjectsTaught = subjectsTaught;
    }

    // Method to view all subjects
    public void viewSubjectsTaught() {
        System.out.println("Subjects taught by " + name + ":");
        for (Subject subject : subjectsTaught) {
            System.out.println("- " + subject.getSubjectName());
        }
    }

    // Optional: Getters and setters
    public List<Subject> getSubjectsTaught() {
        return subjectsTaught;
    }

    public void setSubjectsTaught(List<Subject> subjectsTaught) {
        this.subjectsTaught = subjectsTaught;
    }
}
