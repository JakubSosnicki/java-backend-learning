package com.sosnicki;

public class InventoryItem {

    private int productId;
    private String name;
    private int stock;

    public InventoryItem(int productId, String name, int stock) {
        if(stock < 0){
            throw new IllegalArgumentException("Stock cannot be less than 0");
        }

        this.productId = productId;
        this.name = name;
        this.stock = stock;
    }

    public int getProductId() {
        return productId;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if(stock < 0) {
            throw new IllegalArgumentException("Stock cannot be less than 0");
        }
        this.stock = stock;
    }
}
