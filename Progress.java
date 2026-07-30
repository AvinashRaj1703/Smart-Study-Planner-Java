public class Progress {

    private int completedTasks;
    private int totalTasks;

    public Progress(int completedTasks, int totalTasks) {
        this.completedTasks = completedTasks;
        this.totalTasks = totalTasks;
    }

    public void showProgress() {

        System.out.println("\n===== Progress Report =====");

        System.out.println("Completed Tasks : " + completedTasks);
        System.out.println("Total Tasks     : " + totalTasks);

        if (totalTasks == 0) {
            System.out.println("Progress : 0%");
            return;
        }

        double percent = (completedTasks * 100.0) / totalTasks;

        System.out.printf("Progress : %.2f%%\n", percent);
    }
}