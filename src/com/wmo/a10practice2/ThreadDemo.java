package com.wmo.a10practice2;

public class ThreadDemo {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.setName("小红");
        t2.setName("小兰");

        t1.start();
        t2.start();
    }
}
