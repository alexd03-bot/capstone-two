package com.pluralsight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        Drink drink = new Drink("Sprite", Size.LARGE);
        Pizza pizza = new Pizza(Size.MEDIUM);
        pizza.addTopping("feta", 1);
        order.addDrink(drink);
        order.addPizza(pizza);
        System.out.println(order.getTotal());

    }
}
