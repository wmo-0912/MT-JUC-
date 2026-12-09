package com.wmo.a01;


public class ThreadDemo {
    public static void main(String[] args) {
        MyThread t1 = new MyThread("t1");
        MyThread t2 = new MyThread("t2");


//        t1.setName("t1");
//        t2.setName("t2");


//        t1.run();
//        t2.run();
        t1.start();
        t2.start();
    }
}