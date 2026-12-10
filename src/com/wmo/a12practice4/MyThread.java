package com.wmo.a12practice4;

public class MyThread extends Thread{

    static int count = 3;

    public void run(){
        synchronized (MyThread.class) {
            if(count == 0){
                System.out.println(getName() + "没抢到");
            }else {
                count--;
                System.out.println(getName() + "抢到了" + (100 / 3) + "元");
            }
        }

    }
}
