public class Assignment {

    private String title;
    private String dueDate;

    public Assignment(String title, String dueDate) {
        this.title = title;
        this.dueDate = dueDate;
    }

    public String getTitle() {
        return title;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void displayAssignment() {
        System.out.println("Title    : " + title);
        System.out.println("Due Date : " + dueDate);
    }
}