package com.kuspanova.middle.third;

/**
 * Паттерн цепочка обязанностей
 */
public class Main {
    public static void main(String[] args) {
        Handler manager = new Manager();
        Handler director = new Director();
        Handler ceo = new CEO();

        manager.setNext(director);
        director.setNext(ceo);

        manager.handle(3000);
    }
}
