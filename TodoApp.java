import java.util.ArrayList;
import java.util.Scanner;

public class TodoApp {

    private static ArrayList<TodoTask> tasks = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> createTask();
                case 2 -> readTasks();
                case 3 -> updateTask();
                case 4 -> deleteTask();
                case 5 -> {
                    System.out.println("Exiting application... Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // ---------------------- MENU UI ----------------------
    private static void showMenu() {
        System.out.println("\n===== TODO TASK MANAGER =====");
        System.out.println("1. Create Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. Update Task");
        System.out.println("4. Delete Task");
        System.out.println("5. Exit");
    }

    // ---------------------- CRUD ----------------------

    private static void createTask() {
        System.out.println("\n--- Create New Task ---");

        System.out.print("Enter task title: ");
        String title = scanner.nextLine();

        double hours = readDouble("Enter estimated hours: ");

        TodoTask task = new TodoTask(nextId++, title, hours);
        tasks.add(task);

        System.out.println("Task created successfully!");
    }

    private static void readTasks() {
        System.out.println("\n--- All Tasks ---");

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (TodoTask task : tasks) {
            task.display();  // Polymorphism
        }
    }

    private static void updateTask() {
        System.out.println("\n--- Update Task ---");

        int id = readInt("Enter Task ID to update: ");

        TodoTask task = findTaskById(id);
        if (task == null) {
            System.out.println("Task not found.");
            return;
        }

        System.out.print("Enter new title: ");
        String newTitle = scanner.nextLine();
        task.updateTitle(newTitle);

        double newHours = readDouble("Enter new estimated hours: ");
        task.updateEstimatedHours(newHours);

        System.out.println("Task updated successfully!");
    }

    private static void deleteTask() {
        System.out.println("\n--- Delete Task ---");

        int id = readInt("Enter Task ID to delete: ");

        TodoTask task = findTaskById(id);
        if (task == null) {
            System.out.println("Task not found.");
            return;
        }

        tasks.remove(task);
        System.out.println("Task deleted.");
    }

    // ---------------------- HELPERS ----------------------

    private static TodoTask findTaskById(int id) {
        for (TodoTask task : tasks) {
            if (task.id == id) return task;
        }
        return null;
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Try again.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }
}
