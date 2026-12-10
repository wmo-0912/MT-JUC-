package com.wmo.a13practice5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MyThread extends Thread{

   ArrayList<Integer> list = new ArrayList<>();

   int price = 0;

   public MyThread(ArrayList<Integer> list) {
           this.list = list;
   }
    public void run(){
       while(true){
           synchronized (MyThread.class) {
               if(list.size() == 0){
                   break;
               }else {
                   Collections.shuffle(list);
                   price = list.get(0);
                   list.remove(0);
                   System.out.println(getName() + "又产生了一个" + price + "大奖");
               }
           }
           try {
               sleep(300);
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
       }
    }
}
