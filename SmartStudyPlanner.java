import java.util.ArrayList;

public class SmartStudyPlanner {

    private ArrayList<Subject> subjects = new ArrayList<>();
    private ArrayList<Assignment> assignments = new ArrayList<>();
    private ArrayList<StudySession> sessions = new ArrayList<>();

    public void addSubject(Subject subject) {
        subjects.add(subject);
        System.out.println("Subject Added Successfully.");
    }

    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
        System.out.println("Assignment Added Successfully.");
    }

    public void addStudySession(StudySession session) {
        sessions.add(session);
        System.out.println("Study Session Added Successfully.");
    }

    public void showSubjects() {

        if (subjects.isEmpty()) {
            System.out.println("No Subjects Available.");
            return;
        }

        System.out.println("\n===== Subjects =====");

        for (Subject s : subjects) {
            s.displaySubject();
        }
    }

    public void showAssignments() {

        if (assignments.isEmpty()) {
            System.out.println("No Assignments Available.");
            return;
        }

        System.out.println("\n===== Assignments =====");

        for (Assignment a : assignments) {
            a.displayAssignment();
            System.out.println();
        }
    }

    public void showStudySessions() {

        if (sessions.isEmpty()) {
            System.out.println("No Study Sessions Available.");
            return;
        }

        System.out.println("\n===== Study Sessions =====");

        for (StudySession s : sessions) {
            s.displaySession();
        }
    }

    public int getAssignmentCount() {
        return assignments.size();
    }
}