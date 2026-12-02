package com.pluralsight;

public class Topping {
    private String name;
    private int quantity;

    public Topping(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }
    public int getQuantity() {
        return quantity;
    }

}
