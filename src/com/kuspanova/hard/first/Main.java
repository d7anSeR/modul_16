package com.kuspanova.hard.first;

public class Main {
    public static void main(String[] args) {
        Subscription subscription = new Subscription();
        subscription.addSubs(1);
        subscription.addSubs(2);
        subscription.addSubs(3);
        subscription.addSubs(3);
        subscription.removeSubs(5);
        subscription.addIssue(1);
        subscription.addIssue(2);
    }
}
