package com.wmo.a07waitnodify;

public class Foodie extends Thread {

    static int COUNT = 10;

    @Override
    public void run() {
        while (true) {
            synchronized (Desk.LOCK) {
                if(COUNT == 0){
                    break;
                }else{
                    if(Desk.FLAG == 0){
                        try {
                            Desk.LOCK.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }else {
                        COUNT--;
                        System.out.println("吃了一碗还能吃" + COUNT + "碗！！！");
                        Desk.FLAG = 0;
                        Desk.LOCK.notifyAll();
                    }
                }
            }
        }
    }
}
