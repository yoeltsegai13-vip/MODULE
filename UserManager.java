package user;

import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private final List<String> users = new ArrayList<>();

    public void addUser(String name) {
        users.add(name);
    }

    public List<String> all() {
        return users;
    }

    public void display() {
        System.out.println("=== Users ===");
        users.forEach(u -> System.out.println("- " + u));
    }
}

