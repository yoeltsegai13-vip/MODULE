package user;

import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private List<String> users = new ArrayList<>();

    public void addUser(String name) {
        users.add(name);
    }

    public List<String> getUsers() {
        return users;
    }

    public void displayUsers() {
        System.out.println("=== Registered Users ===");
        for (String user : users) {
            System.out.println("- " + user);
        }
    }
}
