import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        User user = new User("admin", "1234");

        System.out.println("===== SMART STUDY PLANNER =====");

        System.out.print("Username : ");
        String uname = sc.next();

        System.out.print("Password : ");
        String pass = sc.next();

        if (!user.login(uname, pass)) {
            System.out.println("Invalid Username or Password.");
            return;
        }

        System.out.println("\nLogin Successful!");
        System.out.println("Welcome " + user.getUsername());

        SmartStudyPlanner planner = new SmartStudyPlanner();

        while (true) {

            System.out.println("\n==============================");
            System.out.println("1. Add Subject");
            System.out.println("2. View Subjects");
            System.out.println("3. Add Assignment");
            System.out.println("4. View Assignments");
            System.out.println("5. Add Study Session");
            System.out.println("6. View Study Sessions");
            System.out.println("7. Show Progress");
            System.out.println("8. Exit");
            System.out.println("==============================");

            try {

                System.out.print("Enter Choice : ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        sc.nextLine();

                        System.out.print("Enter Subject Name : ");
                        String subject = sc.nextLine();

                        planner.addSubject(new Subject(subject));
                        break;

                    case 2:

                        planner.showSubjects();
                        break;

                    case 3:

                        sc.nextLine();

                        System.out.print("Assignment Title : ");
                        String title = sc.nextLine();

                        System.out.print("Due Date : ");
                        String date = sc.nextLine();

                        planner.addAssignment(new Assignment(title, date));

                        break;

                    case 4:

                        planner.showAssignments();
                        break;

                    case 5:

                        sc.nextLine();

                        System.out.print("Subject Name : ");
                        String sub = sc.nextLine();

                        System.out.print("Study Hours : ");
                        int hours = sc.nextInt();

                        planner.addStudySession(new StudySession(sub, hours));

                        break;

                    case 6:

                        planner.showStudySessions();
                        break;

                    case 7:

                        Progress progress = new Progress(planner.getAssignmentCount(), 10);
                        progress.showProgress();

                        break;

                    case 8:

                        System.out.println("Thank You for using Smart Study Planner.");
                        sc.close();
                        return;

                    default:

                        System.out.println("Invalid Choice.");

                }

            } catch (InputMismatchException e) {

                System.out.println("Please enter a valid number.");
                sc.nextLine();

            }

        }

    }
}