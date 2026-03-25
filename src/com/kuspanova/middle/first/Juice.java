package com.kuspanova.middle.first;

public class Juice extends Drink {
    @Override
    public void makeDrink() {
        System.out.println("---Готовим сок---");
    }

    @Override
    public void pourIntoCup() {
        System.out.println("---Наливаем сок в чашку---");
    }
}