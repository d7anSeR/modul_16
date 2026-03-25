package com.kuspanova.middle.third;

class Manager extends Handler {
    public void handle(int amount) {
        if (amount <= 1000) {
            System.out.println("Менеджер одобрил");
        } else if (next != null) {
            next.handle(amount);
        }
    }
}
