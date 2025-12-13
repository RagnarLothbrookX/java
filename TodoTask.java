public class TodoTask extends BaseTask {
    private double estimatedHours;

    public TodoTask(int id, String title, double estimatedHours) {
        super(id, title);
        this.estimatedHours = estimatedHours;
    }

    @Override
    public void updateTitle(String newTitle) {
        this.title = newTitle;
    }

    public void updateEstimatedHours(double hours) {
        this.estimatedHours = hours;
    }

    @Override
    public void display() {
        System.out.println("Task ID: " + id + ", Title: " + title + ", Hours: " + estimatedHours);
    }
}
