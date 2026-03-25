package com.kuspanova.middle.first;

public class Matcha extends Drink {
    @Override
    public void makeDrink() {
        System.out.println("---Готовим матчу---");
    }

    @Override
    public void pourIntoCup() {
        System.out.println("---Наливаем матчу в чашку---");
    }
}

