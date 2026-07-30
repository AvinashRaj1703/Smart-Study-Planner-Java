public class Subject {

    private String subjectName;

    public Subject(String subjectName) {
        this.subjectName = subjectName;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void displaySubject() {
        System.out.println(subjectName);
    }

    @Override
    public String toString() {
        return subjectName;
    }
}