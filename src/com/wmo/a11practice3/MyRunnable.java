package com.wmo.a11practice3;

import com.wmo.a01.MyThread;

public class MyRunnable implements Runnable {

    static int count = 1;

    @Override
    public void run() {
        while(true){
            synchronized (MyThread.class) {
                if(count  > 100){
                    break;
                }else  {
                    try {
                        Thread.sleep(300);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println(count);
                    count = count + 2;
                }
            }
        }
    }
}
