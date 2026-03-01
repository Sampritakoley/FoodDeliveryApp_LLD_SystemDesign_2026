package RegistryService;

import Enums.OrderStatus;
import Enums.OrderType;
import Factory.OrderFactory;
import Model.Order;
import Model.Restaurant;
import Model.User;

import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private static final OrderManager INSTANCE = new OrderManager();
    private final List<Order> orders = new ArrayList<>();

    private OrderManager() {}

    public static OrderManager getInstance() {
        return INSTANCE;
    }

    public Order createOrder(User user, Restaurant restaurant, OrderType type) {
        Order order = OrderFactory.createOrder(user, restaurant, type);
        orders.add(order);
        user.getCart().clear();
        return order;
    }

    public void updateStatus(Order order, OrderStatus status) {
        order.updateStatus(status);
    }

    public List<Order> getAllOrders() {
        return List.copyOf(orders);
    }
}
