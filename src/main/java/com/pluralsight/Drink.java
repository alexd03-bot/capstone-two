package com.pluralsight;

public class Drink extends Item {
    private String flavor;
    private Size drinkSize;

    public Drink(String flavor, Size drinkSize) {
        this.flavor = flavor;
        this.drinkSize = drinkSize;
    }
    
    @Override
    public double getPrice() {
        double  drinkPrice = 0.0;
        if (this.drinkSize == Size.SMALL) {
            drinkPrice = 2.00;
        } else if (this.drinkSize == Size.MEDIUM) {
            drinkPrice = 2.50;
        } else if (this.drinkSize == Size.LARGE) {
            drinkPrice = 3.00;
        }
        return drinkPrice;
    }
    public String toString() {
        Size size = null;
        double drinkPrice = 0.00;
        return   size + " - $" + drinkPrice;
    }

}
