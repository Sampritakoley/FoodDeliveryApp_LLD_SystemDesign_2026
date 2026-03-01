package Model;

public class CartItem {
    private final MenuItem item;
    private int quantity;
    private int Id;
    static int maxId=0;
    public CartItem(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
        this.Id=++maxId;
    }
    public int getId(){
        return this.Id;
    }
    public double getTotalPrice() {
        return item.getPrice() * quantity;
    }

    public MenuItem getItem() { return item; }
    public int getQuantity() { return quantity; }

    public void increment(int qty) {
        this.quantity += qty;
    }
}
