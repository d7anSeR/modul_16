package com.kuspanova.middle.four;

/**
 * Паттерн стратегия
 */
public class Main {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();

        context.setStrategy(new CardPayment());
        context.pay();

        context.setStrategy(new CashPayment());
        context.pay();
    }
}
