package com.wmo.a05;

public class ThreadDemo {
    public static void main(String[] args) {
        Runnable runnable = new MyRunnable();
        MyRunnable myRunnable = new MyRunnable();

        Thread t1 = new Thread(myRunnable);
        Thread t2 = new Thread(myRunnable);
        Thread t3 = new Thread(myRunnable);
        Thread t4 = new Thread(runnable);

        t1.setName("窗口1");
        t2.setName("窗口2");
        t3.setName("窗口3");
        t4.setName("<UNK>4");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
