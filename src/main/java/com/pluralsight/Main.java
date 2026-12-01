package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        Drink drink = new Drink("Sprite", Size.MEDIUM);
        Pizza pizza = new Pizza(Size.MEDIUM);
        order.addDrink(drink);
        order.addPizza(pizza);
        System.out.println(order.getTotal());

    }
}
