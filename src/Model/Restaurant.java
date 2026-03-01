package Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Restaurant {
    private final String id;
    private final String name;
    private final String address;
    private final List<MenuItem> menu = new ArrayList<>();

    public Restaurant(String name, String address) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.address = address;
    }

    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    public List<MenuItem> getMenu() {
        return Collections.unmodifiableList(menu);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
}
