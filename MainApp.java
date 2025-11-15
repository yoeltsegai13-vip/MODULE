package app;

import user.UserManager;
import item.ItemManager;

public class MainApp {
    public static void main(String[] args) {

        UserManager userManager = new UserManager();
        ItemManager itemManager= new ItemManager();

        // Add Users
        usr.addUser("John Doe");
        usr.addUser("Mary Smith");

        // Add items
        itm.addItem("Laptop");
        itm.addItem("SmartPhone");

        // Display data from both modules
        System.out.println("=== SYSTEM DATA REPORT ===\n");

        userManagerr.displayUsers();
        System.out.println();

        itemManager.displayItems();
    }
}
