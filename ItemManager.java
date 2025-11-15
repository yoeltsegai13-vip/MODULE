package item;

import java.util.ArrayList;
import java.util.List;

public class ItemManager {

    private final List<String> items = new ArrayList<>();

    public void add(String item) {
        items.add(item);
    }

    public void print() {
        items.forEach(System.out::println);
    }
}
