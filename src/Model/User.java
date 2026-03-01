package Model;

import java.util.UUID;

public class User {
    private final String id;
    private final String name;
    private final String address;
    private final Cart cart = new Cart();

    public User(String name, String address) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.address = address;
    }

    public Cart getCart() {
        return cart;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
}
