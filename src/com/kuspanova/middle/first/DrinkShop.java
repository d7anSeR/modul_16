package com.kuspanova.middle.first;

public class DrinkShop {

    public Drink orderDrink(String type) {
        Drink drink = null;

        if ("coffee".equals(type)) {
            drink = new Coffee();
        } else if ("juice".equals(type)) {
            drink = new Juice();
        } else if ("tea".equals(type)) {
            drink = new Tea();
        } else if ("matcha".equals(type)) {
            drink = new Matcha();
        }

        drink.makeDrink();
        drink.pourIntoCup();

        System.out.println("Вот ваш напиток! Спасибо, приходите еще!");
        return drink;
    }
}
