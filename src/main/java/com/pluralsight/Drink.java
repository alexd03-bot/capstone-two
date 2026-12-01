package com.pluralsight;

public class Drink extends Item {
    private String flavor;
    private Size drinkSize;

    public Drink(String flavor, Size drinkSize) {
        this.flavor = flavor;
        this.drinkSize = drinkSize;
    }
    public double getPrice() {
        double price = 0.0;
        if (this.drinkSize == Size.SMALL) {
            price = 2.00;
        } else if (this.drinkSize == Size.MEDIUM) {
            price = 2.50;
        } else if (this.drinkSize == Size.LARGE) {
            price = 3.00;
        }
        return price;
    }
}
