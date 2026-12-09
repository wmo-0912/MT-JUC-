package com.wmo.a02;

public class MyRunDaemon implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            System.out.println("HelloWorld" + Thread.currentThread().getName() + "--" + i);
        }
    }
}
