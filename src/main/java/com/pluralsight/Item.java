package com.pluralsight;

public class Item {
    private String size;
    private double price;

    public Item(String size, double price) {
        this.size = size;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}
