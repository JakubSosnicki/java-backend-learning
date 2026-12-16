public class CartItem {

    private final String productName;
    private final double price;
    private final int quantity;

    /**
     * Validation implements bussines logic
     * @param productName
     * @param price
     * @param quantity
     */
    public CartItem(String productName, double price, int quantity) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be null or blank");
        }
        if (price < 0 || Double.isFinite(price)) {
            throw new IllegalArgumentException("Price cannot be negative, zero, infinity or NaN");
        }
        if (quantity <= 0){
            throw new IllegalArgumentException("Quantity must be positive number");
        }
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double totalItemPrice () {
        return quantity * price;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "CartItem{" +
                "productName='" + productName + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }
}
