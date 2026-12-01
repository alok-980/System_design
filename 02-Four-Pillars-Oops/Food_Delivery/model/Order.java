package Food_Delivery.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {

    private final List<MenuItem> items = new ArrayList<MenuItem>();

    public void addItem(MenuItem item) {
        if (items.size() == 20) {
            throw new IllegalStateException();
        }
        items.add(item);
    }

    public List<MenuItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double getTotalAmount() {
        double total = 0;
        for (MenuItem item : items) {
            total += item.getPrice();
        }
        return total;
    }
}
