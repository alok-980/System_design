package Food_Delivery;

import java.util.List;
import Food_Delivery.model.MenuItem;
import Food_Delivery.model.Order;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        MenuItem dosa = new MenuItem("Dosa", 120);
        MenuItem paneer = new MenuItem("Paneer", 250);

        order.addItem(dosa); // Rs 120
        order.addItem(paneer); // Rs 250

        try {
            List<MenuItem> items = order.getItems();
            items.clear(); // Ye ab order ki list ko delete nahi kar payega
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify order items directly!");
        }

        System.out.println(order.getTotalAmount()); // Output: 370.0
    }
}
