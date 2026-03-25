package com.kuspanova.middle.first;

/**
 * Паттерн фабрика
 */
public class Main {
    public static void main(String[] args) {
        DrinkShop drinkShop = new DrinkShop();
        drinkShop.orderDrink("juice");
        drinkShop.orderDrink("tea");
        drinkShop.orderDrink("coffee");
        drinkShop.orderDrink("tea");
        drinkShop.orderDrink("matcha");
    }
}
