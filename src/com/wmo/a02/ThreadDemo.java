package com.wmo.a02;

import com.wmo.a01.MyThread;
import com.wmo.a03.MyCall;

public class ThreadDemo {
    public static void main(String[] args) {
        MyRun r = new MyRun();

        Thread t1 = new Thread(r);
        Thread t2 = new Thread(r);
        Thread t3 = new Thread(new MyRunDaemon());

        System.out.println(Thread.currentThread().getName());

        t1.setName("t1");
        t2.setName("t2");
        t3.setName("t3");

//        t1.setPriority(Thread.MIN_PRIORITY);
//        t2.setPriority(Thread.MAX_PRIORITY);

        t3.setDaemon(true);

        t1.start();
        t2.start();
        t3.start();

    }
}
