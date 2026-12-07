package com.pluralsight;

import com.pluralsight.pizzaChoices.Cheese;
import com.pluralsight.pizzaChoices.Meats;

import java.util.ArrayList;
import java.util.Scanner;

import static com.pluralsight.pizzaChoices.Cheese.*;

public class Main {
    private static Order order = new Order();
    public static void main(String[] args) {

        welcome();

    }
    public static void welcome() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                \n<<<Big Slendy's Slice of Horror!>>>
                         "You'll kill to eat here!"
                            Would you like to:
                    1. Get started on your order?
                    2. Leave (You Can't.)\n
                """);
        int welcomeChoice = scanner.nextInt();
        switch (welcomeChoice) {
            case 1:
                    menu();
                    break;
            case 2:
                    System.out.println("\nNo.\n");
                    menu();
                    break;
            default:
                System.out.println("\nInvalid choice, just order already.\n");
                menu();
        }
    }

    private static void menu() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                        \nWhat would you like?
                    1. Pizza
                    2. Drink(s)
                    3. Garlic Knots (10 pcs because every other shop only gives you 5 for some reason)
                    4. Go back home (Our menu home of course, you are stuck here
                    5. Checkout\n
                    """);

        int menuChoices = scanner.nextInt();
        switch (menuChoices) {
            case 1:
                makePizza();
                break;
            case 2:
                makeDrink();
                break;
            case 3:
                getGarlicKnots();
                break;
            case 4:
                System.out.println("\nIndecisive but whatever.\n");
                welcome();
                break;
            case 5:
                checkout();
                break;
            default:
                System.out.println("\nYou have to choose an option dude.\n");
                menu();
        }
    }

    private static void makePizza() {
        Pizza p;
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                            \nLet's make-a da pizza!
                Select each option to add it to your order
                Choose a size:
                    a. 8''
                    b. 12''
                    c. 16''
                X. Go back\n
                """);
        String pizzaChoice = scanner.next();
        switch (pizzaChoice) {
            case "a":
                System.out.println("\nIf that's all.\n");
                p = new Pizza(Size.SMALL);
                addNewTopping(p);
                break;
            case "b":
                System.out.println("\nYum.\n");
                p = new Pizza(Size.MEDIUM);
                addNewTopping(p);
                break;
            case "c":
                System.out.println("\nThe correct choice.\n");
                p = new Pizza(Size.LARGE);
                addNewTopping(p);
                break;
            case "x":
                menu();
                break;
            default:
                System.out.println("Choose an actual option");
                makePizza();
        }

    }

    private static void addNewTopping(Pizza p) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                        \nToppings
                1. Meat
                2. Cheese
                3. Finish! (add pizza to order and go to home screen)
                4. Go back to menu.\n
                """);
        int chooseTopping = scanner.nextInt();
        switch (chooseTopping) {
            case 1:
                meatTop(p);
                break;
            case 2:
                cheeseTop(p);
                break;
            case 3:
                order.addPizza(p);
                welcome();
                break;
            case 4:
                menu();
                break;
            default:
                System.out.println("\nChoose a valid option\n");
        }
    }

    private static void meatTop(Pizza p) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                                        Meats:
        PEPPERONI, SAUSAGE, HAM, BACON, CHICKEN, MEATBALL
        What do you want?:
        """);
        String meatChoice = scanner.next();
        boolean choice = false;
        for (Meats m : Meats.values()) {
            if (m.name().equalsIgnoreCase(meatChoice)) {
                choice = true;
                p.addTopping(meatChoice, 1);
                addNewTopping(p);
                break;
            }  else {
                System.out.println("We ain't got that.");
            }
            //insert fix
        }
    }

    private static void cheeseTop(Pizza p) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                                        Cheeses:
        MOZZARELLA, PARMESAN, RICOTTA, GOAT CHEESE, FETA
        What do you want?: """);
        String cheeseChoice = scanner.next().toUpperCase();

        boolean choice = false;
        for (Cheese c : Cheese.values()) {

            if (c.name().equals(cheeseChoice)) {
                choice = true;
                System.out.println("Good choice.");
                p.addTopping(cheeseChoice, 1);
                addNewTopping(p);
                break;

            } else {
                System.out.println("We ain't got that.");
                cheeseTop(p);
            }
//insert fix
        }
    }

    private static void makeDrink() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                
                \nWe only sell root beer, take it or leave it.
                Pick a size:
                1. Small
                2. Medium
                3. Large:\n
                """);
        int drinkChoice = scanner.nextInt();
        switch (drinkChoice) {
            case 1:
                order.addDrink(new Drink("root beer", Size.SMALL));
                menu();
                break;
            case 2:
                order.addDrink(new Drink("root beer", Size.MEDIUM));
                menu();
                break;
            case 3:
                order.addDrink(new Drink("root beer", Size.LARGE));
                menu();
                break;
            default:
                System.out.println("You gotta buy it, sorry not sorry.");
                makeDrink();
        }
    }

    private static void getGarlicKnots() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nGood choice. Order something else or leave (or try to at least).\n");
        order.addKnots(new GarlicKnots());
        menu();
    }

    private static void checkout() {
        System.out.println("\n" + order + ": " + "$" + order.getTotal());
    }


}
