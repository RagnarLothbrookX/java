public abstract class BaseTask implements Displayable {
    protected int id;
    protected String title;

    public BaseTask(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public abstract void updateTitle(String newTitle);

    @Override
    public void display() {
        System.out.println("Task ID: " + id + ", Title: " + title);
    }
}
