package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        Drink drink = new Drink("large", 2.0, "cherry");
        order.addDrink(drink);
        System.out.println(order.getTotal());

    }
}
