package Model;

import Enums.OrderStatus;
import Enums.OrderType;

import java.util.List;
import java.util.UUID;

public class Order {
    private final String id;
    private final User user;
    private final Restaurant restaurant;
    private final List<CartItem> items;
    private final OrderType type;
    private OrderStatus status;
    private final double totalAmount;

    public Order(User user, Restaurant restaurant, List<CartItem> items, OrderType type) {
        this.id = UUID.randomUUID().toString();
        this.user = user;
        this.restaurant = restaurant;
        this.items = List.copyOf(items);
        this.type = type;
        this.status = OrderStatus.CREATED;
        this.totalAmount = calculateTotal();
    }

    private double calculateTotal() {
        return items.stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();
    }

    public void updateStatus(OrderStatus status) {
        this.status = status;
    }

    public String getId() { return id; }
    public OrderStatus getStatus() { return status; }
    public double getTotalAmount() { return totalAmount; }
}
