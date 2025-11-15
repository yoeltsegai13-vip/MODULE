package item;

import java.util.ArrayList;
import java.util.List;

public class ItemManager {
    private List<String> items = new ArrayList<>();

    public void addItem(String itemName) {
        items.add(itemName);
    }

    public List<String> getItems() {
        return items;
    }

    public void displayItems() {
        System.out.println("=== Available Items ===");
        for (String item : items) {
            System.out.println("- " + item);
        }
    }
}