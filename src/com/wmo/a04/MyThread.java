package com.wmo.a04;

public class MyThread extends Thread {

    static int ticket = 0;

    static Object lock = new Object();

    @Override
    public void run() {
        while(true){
                synchronized (lock){
                if(ticket < 100){
                    ticket++;
                    System.out.println(Thread.currentThread().getName() + "窗口正在卖第" + ticket + "张票！！！");
                }else {
                    break;
                }
            }
        }
    }
}
