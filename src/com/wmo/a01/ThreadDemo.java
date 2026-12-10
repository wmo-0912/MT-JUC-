package com.wmo.a01;


public class ThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread("1");


        t1.start();
//        t1.join();

        for (int i = 0; i < 100; i++) {
            System.out.println("main thread");
        }
//        MyThread t2 = new MyThread("2");


//        t1.setName("t1");
//        t2.setName("t2");


//        t1.run();
//        t2.run();

//        t2.start();
    }
}