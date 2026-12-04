package com.pluralsight;

import com.pluralsight.pizzaChoices.*;

import java.util.ArrayList;

public class Pizza extends Item {
//    private Cheese cheese;
//    private Crust crust;
//    private Meats meat;
//    private RegularToppings regTop;
//    private Sauces sauce;
//    private Sides side;
    private ArrayList<Topping> toppings;
    private Size pizzaSize;

    public Pizza(Size pizzaSize) {
        this.pizzaSize = pizzaSize;
        this.toppings = new ArrayList<>();
    }
    public void addTopping(String name, int quantity) {
        this.toppings.add(new Topping(name, quantity));
    }

    @Override
    public double getPrice() {
        double price = 0.00;
        double pizzaPrice = 0.00;
        double cheesePrice = 0.00;
        double meatPrice = 0.00;

// break

        if (this.pizzaSize == Size.SMALL) {
            pizzaPrice += 8.50;
        } else if (this.pizzaSize == Size.MEDIUM) {
            pizzaPrice += 12.00;
        } else if (this.pizzaSize == Size.LARGE) {
            pizzaPrice += 16.50;
        }

// break

        for (Topping t : toppings) {
            String name = t.getName().toUpperCase();

            try {
                Cheese.valueOf(t.getName().toUpperCase());
                if (this.pizzaSize == Size.SMALL) {
                    cheesePrice = 0.75;
                    if (t.getQuantity() > 1) {
                        cheesePrice += 0.30;
                    }
                } else if (this.pizzaSize == Size.MEDIUM) {
                    cheesePrice = 1.50;
                    if (t.getQuantity() > 1) {
                        cheesePrice += 0.60;
                    }
                } else if (this.pizzaSize == Size.LARGE) {
                    cheesePrice = 2.25;
                    if (t.getQuantity() > 1) {
                        cheesePrice += 0.90;
                    }
                }
            } catch (IllegalArgumentException e) {}
        }

// break

        for (Topping t : toppings) {
            String name = t.getName().toUpperCase();

            try {
                Meats.valueOf(t.getName().toUpperCase());
                if (this.pizzaSize == Size.SMALL) {
                    meatPrice += 1.00;
                    if (t.getQuantity() > 1) {
                        meatPrice += 0.50;
                    }
                } else if (this.pizzaSize == Size.MEDIUM) {
                    meatPrice += 2.00;
                    if (t.getQuantity() > 1) {
                        meatPrice += 1.00;
                    }
                } else if (this.pizzaSize == Size.LARGE) {
                    meatPrice += 3.00;
                    if (t.getQuantity() > 1) {
                        meatPrice += 1.50;
                    }
                }
            } catch (IllegalArgumentException e) {}
        }

// break
        price = pizzaPrice + cheesePrice + meatPrice;

        return price;
    }

    public String toString() {
        String result = "";
        if (toppings != null && !toppings.isEmpty()) {
            result += " with: ";
            for (int i = 0; i < toppings.size(); i++) {
                Topping t = toppings.get(i);

                result += t.getName();
                if (t.getQuantity() > 1) {
                    result += "(" + t.getQuantity() + ")";
                }

                if (i < toppings.size()) {
                    result += ", ";
                }
            }
        } else {
            result += "no toppings";
        }

        return pizzaSize + result + ": $" + getPrice();
    }

}