package Factory;

import Enums.OrderType;
import Model.Order;
import Model.Restaurant;
import Model.User;

public class OrderFactory {
    public static Order createOrder(User user,
                                    Restaurant restaurant,
                                    OrderType type) {
        return new Order(
                user,
                restaurant,
                user.getCart().getItems(),
                type
        );
    }
}
