package com.pluralsight;

import java.util.ArrayList;

public class Order {
    private ArrayList<Item> order;

    public Order() {
        this.order = new ArrayList<>();
    }
    public void addDrink(Drink drink) {
        this.order.add(drink);
    }

    public void addPizza(Pizza pizza) {
        this.order.add(pizza);
    }


    public double getTotal() {
        double total= 0.0;
        for (Item i : order) {
            total += i.getPrice();
        }
        return total;
    }
}
