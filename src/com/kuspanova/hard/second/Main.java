package com.kuspanova.hard.second;

public class Main {
    public static void main(String[] args) {
        Singleton s1 = Singleton.INSTANCE;
        Singleton s2 = Singleton.INSTANCE;

        s1.setValue(100);
        System.out.println(s2.getValue());
        System.out.println(s1 == s2);
    }
}
