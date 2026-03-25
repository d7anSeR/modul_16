package com.kuspanova.middle.first;

public class Tea extends Drink {
    @Override
    public void makeDrink() {
        System.out.println("---Готовим чай---");
    }

    @Override
    public void pourIntoCup() {
        System.out.println("---Наливаем чай в чашку---");
    }
}
