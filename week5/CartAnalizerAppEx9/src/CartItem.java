public class CartItem {
    private String productName;
    private double price;
    private int quantity;

    public CartItem(String productName, double price, int quantity) {
        if (productName == null) {
            throw new IllegalArgumentException();
        }
        if (price <= 0) {
            throw new IllegalArgumentException();
        }
        if (quantity < 0){
            throw new IllegalArgumentException();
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
        return quantity*price;
    }


}
