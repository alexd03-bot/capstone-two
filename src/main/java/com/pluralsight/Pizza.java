package com.pluralsight;

public class Pizza extends Item {
    public Pizza(String size, double price) {
        super(size, price);
    }
    public double getPrice() {
        double price = 5.0;
        return price;
    }

}
