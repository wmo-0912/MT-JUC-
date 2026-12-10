package com.wmo.a09practice1;

public class MyThread extends Thread {

    static int count = 1000;

    @Override
    public void run() {
        while (true) {
            synchronized (MyThread.class) {

                if(count == 0){
                    break;
                }else{
                    try {
                        sleep(3000);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    count--;
                    System.out.println(getName() + "卖出了1张还剩" + count + "张");
                }
            }
        }

    }
}
