void main() {
    Order order1 = new Order(1, "Adi", 40.99, OrderStatus.PAID);
    Order order2 = new Order(2, "Kuba", 100, OrderStatus.PAID);
    Order order3 = new Order(3, "Adi", 1199.99, OrderStatus.PENDING);
    Order order4 = new Order(4, "Adi", 2000, OrderStatus.CANCELLED);
    Order order5 = new Order(5, "Kasia", 30000, OrderStatus.PENDING);

    SalesReport salesReport = new SalesReport(new ArrayList<>(List.of(order1, order2, order3, order4, order5)));


    List<Order> list1 = salesReport.getPaidOrders();
    list1.forEach(System.out::println);

    System.out.println();

    list1 = salesReport.getOrdersAbove(2);
    list1.forEach(System.out::println);

    System.out.println();

    List<String> list2 = salesReport.getCustomerNames();
    list2.forEach(System.out::println);

    System.out.println();

    System.out.println(salesReport.getTotalPaidRevenue());

    System.out.println();

    list1 = salesReport.getTop3Orders();
    list1.forEach(System.out::println);

}
