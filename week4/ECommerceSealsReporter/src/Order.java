public class Order {
    private int id;
    private String customerName;
    private double amount;
    private OrderStatus status;

    public Order(int id, String customerName, double amount, OrderStatus status) {
        this.id = id;
        this.customerName = customerName;
        this.amount = amount;
        this.status = status;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public double getAmount() {
        return amount;
    }

    public String getCustomerName() {
        return customerName;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", amount=" + amount +
                ", status=" + status +
                '}';
    }
}
