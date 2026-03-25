package com.kuspanova.middle.second;

public class Facade {
    private static DVD dvd = new DVD();
    private static Sound sound = new Sound();
    private static TV tv = new TV();

    static void watch(){
        dvd.on();
        sound.on();
        tv.on();
    }
}
