package com.sosnicki;

public class Supplier implements Identifiable{
    private int id;
    private String companyName;

    public Supplier(int id, String companyName) {
        this.id = id;
        this.companyName = companyName;
    }

    @Override
    public int getId() {
        return id;
    }
}
