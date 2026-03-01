package RegistryService;

import Model.Restaurant;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RestaurantManager {
    private static final RestaurantManager INSTANCE = new RestaurantManager();
    private final List<Restaurant> restaurants = new ArrayList<>();

    private RestaurantManager() {}

    public static RestaurantManager getInstance() {
        return INSTANCE;
    }

    public void addRestaurant(Restaurant restaurant) {
        restaurants.add(restaurant);
    }

    public Optional<Restaurant> findById(String id) {
        return restaurants.stream()
                .filter(r -> r.getId().equals(id))
                .findFirst();
    }

    public List<Restaurant> getAll() {
        return List.copyOf(restaurants);
    }
}
