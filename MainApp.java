package app;

import user.UserManager;
import item.ItemManager;

public class MainApp {
    public static void main(String[] args) {

        UserManager u = new UserManager();
        ItemManager i = new ItemManager();

        u.addUser("John");
        i.addItem("Laptop");

        u.displayUsers();
        i.displayItems();
    }
}
