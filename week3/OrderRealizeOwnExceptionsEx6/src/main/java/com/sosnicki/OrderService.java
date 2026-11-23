package com.sosnicki;

import java.util.HashMap;
import java.util.Map;

public class OrderService {
    private final Map<Integer,InventoryItem> map = new HashMap<>();

    public void addProduct(InventoryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        if (map.containsKey(item.getProductId())) {
            throw new IllegalArgumentException("Product ID exist");
        }

        map.put(item.getProductId(), item);
    }

    public void placeOrder(int productId, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity cannot be 0 or less");
        }

        var item = map.get(productId);

        if (item == null) {
            throw new ProductNotFoundException("Product not found");
        }

        if (item.getStock() >= quantity) {
            item.setStock(item.getStock() - quantity);
        } else {
            throw new InsufficientStockException("Out of stock");
        }

    }

}
