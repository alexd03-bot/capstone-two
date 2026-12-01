package com.pluralsight;

public class Drink extends Item{
    private String flavor;

    public Drink(String size, double price, String flavor) {
        super(size, price);
        this.flavor = flavor;
    }
    public double getPrice() {
        double price = 2.0;
        return price;
    }
}
