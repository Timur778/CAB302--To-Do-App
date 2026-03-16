import java.util.ArrayList;

public class User {

    private String username;
    private String password;
    private ArrayList<ToDoItem> todoItems = new ArrayList<>();

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public ArrayList<ToDoItem> getTodoItems() {
        return todoItems;
    }
}