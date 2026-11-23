import com.sosnicki.InsufficientStockException;
import com.sosnicki.InventoryItem;
import com.sosnicki.OrderService;
import com.sosnicki.ProductNotFoundException;

void main() {
    OrderService orderService = new OrderService();
    InventoryItem item1 = new InventoryItem(101,"Desktop", 5);
    InventoryItem item2 = new InventoryItem(102,"Mouse", 12);
    InventoryItem item3 = new InventoryItem(103,"Screen", 0);

    orderService.addProduct(item1);
    orderService.addProduct(item2);
    orderService.addProduct(item3);

    try{
        orderService.placeOrder(101,2);
        System.out.println("Success");
    } catch (RuntimeException e) {
        System.out.println(e.getMessage());
    }

    try{
        orderService.placeOrder(101,5);
        System.out.println("Success");
    } catch (InsufficientStockException e) {
        System.out.println(e.getMessage());
    }

    try{
        orderService.placeOrder(999,1);
        System.out.println("Success");
    } catch (ProductNotFoundException e) {
        System.out.println(e.getMessage());
    }

    try{
        orderService.placeOrder(102,0);
        System.out.println("Success");
    } catch (RuntimeException e) {
        System.out.println(e.getMessage());
    }

    try{
        orderService.placeOrder(103,1);
        System.out.println("Success");
    } catch (InsufficientStockException e) {
        System.out.println(e.getMessage());
    }

    try{
        orderService.placeOrder(102,12);
        System.out.println("Success");
    } catch (RuntimeException e) {
        System.out.println(e.getMessage());
    }

}

