package com.pluralsight;

import java.util.ArrayList;

public class Pizza extends Item {
    private ArrayList<String> toppings;
    private Size pizzaSize;
    public Pizza(Size pizzaSize) {
        this.pizzaSize = pizzaSize;
    }
    
    public double getPrice() {
        double price = 0.0;
        if (this.pizzaSize == Size.SMALL) {
            price = 8.50;
        } else if (this.pizzaSize == Size.MEDIUM) {
            price = 12.00;
        } else if (this.pizzaSize == Size.LARGE) {
            price = 16.50;
        }
        return price;
    }

}
