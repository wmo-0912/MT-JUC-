package com.wmo.a07waitnodify;

public class Cook extends Thread{
    @Override
    public void run() {
        while (true) {
            synchronized (Desk.LOCK){
                if(Foodie.COUNT == 0){
                    break;
                }else {
                    if(Desk.FLAG == 1){
                        try {
                            Desk.LOCK.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }else {
                        Desk.FLAG = 1;
                        System.out.println("我做了一碗来吃！！！");
                        Desk.LOCK.notifyAll();
                    }
                }
            }
        }
    }
}
