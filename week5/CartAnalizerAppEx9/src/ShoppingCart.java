import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private int id;
    private final String customerName;
    private final List<CartItem> items = new ArrayList<>();

    public ShoppingCart(String customerName, int id) {
        this.customerName = customerName;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public boolean addItem (CartItem newItem) {
        return items.add(newItem);
    }
}
