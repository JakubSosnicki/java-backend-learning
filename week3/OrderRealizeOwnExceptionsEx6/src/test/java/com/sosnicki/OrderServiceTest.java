package com.sosnicki;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private OrderService orderService;
    private InventoryItem inventoryItem;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
        inventoryItem = new InventoryItem(1,"Pencil",2);
    }


    @Test
    void addProduct_valid() {
        assertDoesNotThrow(() -> orderService.addProduct(inventoryItem));
    }

    @Test
    void addProduct_null() {
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () -> orderService.addProduct(null));
    }

    @Test
    void addProduct_productIdExist() {
        orderService.addProduct(inventoryItem);
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () -> orderService.addProduct(inventoryItem));
    }

    @Test
    void placeOrder_valid() {
        orderService.addProduct(inventoryItem);
        orderService.placeOrder(1,1);
        assertEquals(1,inventoryItem.getStock());
    }

    @Test
    void placeOrder_productIdNotExist() {
        ProductNotFoundException exception =
                assertThrows(ProductNotFoundException.class, () -> orderService.placeOrder(2,1));
    }

    @Test
    void placeOrder_toLowStock () {
        orderService.addProduct(inventoryItem);
        InsufficientStockException exception =
                assertThrows(InsufficientStockException.class, () -> orderService.placeOrder(1,3));
    }

    @Test
    void placeOrder_orderQuantity0 () {
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () -> orderService.placeOrder(1,0));
    }

    @Test
    void placeOrder_orderQuantityNegativeValue () {
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () -> orderService.placeOrder(1,-1));
    }

}