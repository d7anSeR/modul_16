package com.kuspanova.middle.first;

public class Coffee extends Drink {
    @Override
    public void makeDrink() {
        System.out.println("---Готовим кофе---");
    }

    @Override
    public void pourIntoCup() {
        System.out.println("---Наливаем кофе в чашку---");
    }
}
