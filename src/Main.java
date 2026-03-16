import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<User> users = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Default test user
        users.add(new User("test", "test"));

        boolean running = true;

        while (running) {
            System.out.println("\n=== TO DO LIST ===");
            System.out.println("1. Login");
            System.out.println("2. Sign Up");
            System.out.println("3. Exit");

            System.out.print("Choose option: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Username: ");
                    String username = scanner.nextLine();

                    System.out.print("Password: ");
                    String password = scanner.nextLine();

                    User user = AuthenticationService.logIn(username, password, users);

                    if (user != null) {
                        System.out.println("Login successful!");
                        ToDoList.menu(user);
                    } else {
                        System.out.println("Invalid login.");
                    }
                    break;

                case 2:
                    System.out.print("New username: ");
                    String newUser = scanner.nextLine();

                    System.out.print("New password: ");
                    String newPass = scanner.nextLine();

                    AuthenticationService.signUp(newUser, newPass, users);
                    break;

                case 3:
                    running = false;
                    break;
            }
        }
    }
}