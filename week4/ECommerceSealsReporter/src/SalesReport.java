import java.util.Comparator;
import java.util.List;

public class SalesReport {

    private final List<Order> orderList;

    public SalesReport(List<Order> orderList) {
        this.orderList = orderList;
    }

    public List<Order> getPaidOrders() {

        return orderList.stream()
                .filter(order -> order.getStatus().equals(OrderStatus.PAID))
                .toList();
    }

    public List<Order> getOrdersAbove(double minAmount) {
        return orderList.stream()
                .filter(order -> order.getAmount() > minAmount)
                .toList();
    }

    List<String> getCustomerNames() {
        return orderList.stream()
                .map(Order::getCustomerName)
                .distinct()
                .sorted()
                .toList();

    }

    double getTotalPaidRevenue() {
        return orderList.stream()
                .filter(order -> order.getStatus().equals(OrderStatus.PAID))
                .mapToDouble(Order::getAmount)
                .sum();
    }

    List<Order> getTop3Orders() {
        return orderList.stream()
                .sorted(Comparator.comparing(Order::getAmount).reversed())
                .limit(3)
                .toList();
    }
}
