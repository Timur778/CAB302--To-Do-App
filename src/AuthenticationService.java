import java.util.ArrayList;

public class AuthenticationService {

    public static User logIn(String username, String password, ArrayList<User> users) {

        for (User u : users) {
            if (u.getUsername().equals(username) &&
                    u.getPassword().equals(password)) {
                return u;
            }
        }

        return null;
    }

    public static void signUp(String username, String password, ArrayList<User> users) {

        for (User u : users) {
            if (u.getUsername().equals(username)) {
                System.out.println("Username already exists.");
                return;
            }
        }

        users.add(new User(username, password));
        System.out.println("User created successfully!");
    }
}