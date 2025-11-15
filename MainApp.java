package app;

import user.UserManager;
import item.ItemManager;

public class MainApp {
    public static void main(String[] args) {

        UserManager usr = new UserManager();
        ItemManager itm = new ItemManager();

        usr.addUser("John");
        usr.addUser("Mary");

        itm.addItem("Laptop");
        itm.addItem("Phone");

        System.out.println("=== REPORT ===");
        usr.displayUsers();
        System.out.println();
        itm.displayItems();
    }
}
