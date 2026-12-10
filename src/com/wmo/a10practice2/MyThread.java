package com.wmo.a10practice2;

public class MyThread extends Thread {

    static int count=100;

    @Override
    public void run() {
        while (true) {
            synchronized (MyThread.class) {
                if(count <= 10){
                    break;
                }else {
                    count--;
                    System.out.println(getName() + "送出了一个还剩" + count + "个");
                }
            }
        }
    }
}
