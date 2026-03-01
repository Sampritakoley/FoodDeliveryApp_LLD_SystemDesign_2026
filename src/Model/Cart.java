package Model;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public void addItem(MenuItem item, int qty) {
        for (CartItem cartItem : items) {
            if (cartItem.getItem().getId()==(item.getId())) {
                cartItem.increment(qty);
                return;
            }
        }
        items.add(new CartItem(item, qty));
    }

    public double getTotalAmount() {
        return items.stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();
    }

    public List<CartItem> getItems() {
        return List.copyOf(items);
    }

    public void clear() {
        items.clear();
    }
}
