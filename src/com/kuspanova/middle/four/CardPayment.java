package com.kuspanova.middle.four;

public class CardPayment implements PaymentStrategy{
    @Override
    public void pay() {
        System.out.println("Оплата картой");
    }
}
