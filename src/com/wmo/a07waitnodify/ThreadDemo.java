package com.wmo.a07waitnodify;

public class ThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        Foodie foodie = new Foodie();
        Cook cook = new Cook();

        foodie.start();
        cook.start();
    }
}
