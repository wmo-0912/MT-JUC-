package com.wmo.a02;

public class ThreadDemo {
    public static void main(String[] args) {
        MyRun r = new MyRun();
        Thread t1 = new Thread(r);
        Thread t2 = new Thread(r);

        t1.setName("t1");
        t2.setName("t2");

        t1.start();
        t2.start();

    }
}
