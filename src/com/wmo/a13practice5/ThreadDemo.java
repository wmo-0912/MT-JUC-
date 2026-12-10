package com.wmo.a13practice5;

import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;

public class ThreadDemo {
    public static void main(String[] args) throws InterruptedException {

        ArrayList<Integer> list = new ArrayList<>();

        int count[] = new int[]{10, 5, 20, 50, 100, 200, 500, 2, 80, 200, 700} ;

        for (int i = 0; i < 11; i++) {
            list.add(count[i]);
        }

        MyThread t1 = new MyThread(list);
        MyThread t2 = new MyThread(list);

        t1.setName("抽奖箱1");
        t2.setName("抽奖箱2");

        t1.start();
        t2.start();
    }
}

