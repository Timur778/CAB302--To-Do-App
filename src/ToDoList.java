import java.util.Scanner;

public class ToDoList {

    static Scanner scanner = new Scanner(System.in);

    public static void menu(User user) {

        boolean running = true;

        while (running) {

            System.out.println("\n=== TODO MENU ===");
            System.out.println("1. View tasks");
            System.out.println("2. Add task");
            System.out.println("3. Mark task done");
            System.out.println("4. Delete task");
            System.out.println("5. Logout");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    viewTasks(user);
                    break;

                case 2:
                    addTask(user);
                    break;

                case 3:
                    markDone(user);
                    break;

                case 4:
                    deleteTask(user);
                    break;

                case 5:
                    running = false;
                    break;
            }
        }
    }

    private static void viewTasks(User user) {

        if (user.getTodoItems().isEmpty()) {
            System.out.println("No tasks.");
            return;
        }

        for (int i = 0; i < user.getTodoItems().size(); i++) {
            System.out.println((i + 1) + ". " + user.getTodoItems().get(i));
        }
    }

    private static void addTask(User user) {

        System.out.print("Task description: ");
        String desc = scanner.nextLine();

        user.getTodoItems().add(new ToDoItem(desc));
    }

    private static void markDone(User user) {

        viewTasks(user);

        System.out.print("Task number: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;

        user.getTodoItems().get(index).setCompleted(true);
    }

    private static void deleteTask(User user) {

        viewTasks(user);

        System.out.print("Task number: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;

        user.getTodoItems().remove(index);
    }
}