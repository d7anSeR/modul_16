package com.kuspanova.middle.third;

class Director extends Handler {
    public void handle(int amount) {
        if (amount <= 5000) {
            System.out.println("Директор одобрил");
        } else if (next != null) {
            next.handle(amount);
        }
    }
}