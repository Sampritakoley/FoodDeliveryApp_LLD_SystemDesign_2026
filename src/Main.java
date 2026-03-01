import Enums.CuisineType;
import Enums.FoodType;
import Enums.OrderStatus;
import Enums.OrderType;
import Model.MenuItem;
import Model.Order;
import Model.Restaurant;
import Model.User;
import RegistryService.OrderManager;
import RegistryService.RestaurantManager;
import Strategies.PaymentContext;
import Strategies.UpiPayment;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant("Spice Hub", "Delhi");
        MenuItem pizza = new MenuItem("Pizza", 250, FoodType.VEG, CuisineType.ITALIAN);
        restaurant.addMenuItem(pizza);

        RestaurantManager.getInstance().addRestaurant(restaurant);

        User user = new User("Rahul", "Delhi");
        user.getCart().addItem(pizza, 2);

        Order order = OrderManager.getInstance()
                .createOrder(user, restaurant, OrderType.DELIVERY);

        PaymentContext paymentContext = new PaymentContext(new UpiPayment());
        boolean success = paymentContext.processPayment(order.getTotalAmount());

        if (success) {
            OrderManager.getInstance().updateStatus(order, OrderStatus.PAID);
            System.out.println("Model.Order successful!");
        }
    }
}