package com.wmo.a05;

public class MyRunnable implements Runnable{
    
    static int ticket = 0;
    @Override
    public void run() {
        while(true){
            if (extracted()) break;
        }
    }

    //ctrl+alt+m提取方法
    private static synchronized boolean extracted() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if(ticket < 100){
            ticket++;
            System.out.println(Thread.currentThread().getName() + "窗口正在卖第" + ticket + "张票！！！");
        }else{
            return true;
        }
        return false;
    }
}
