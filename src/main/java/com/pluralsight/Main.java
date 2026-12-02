package com.pluralsight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        Drink drink = new Drink("Sprite", Size.MEDIUM);
        ArrayList<Topping> toppings = new ArrayList<>();
        Pizza pizza = new Pizza(Size.MEDIUM);
        toppings.add(new Topping("feta", 1));
        order.addDrink(drink);
        order.addPizza(pizza);
        System.out.println(order.getTotal());



    }
}
