package com.wmo.a14practice;

import java.util.ArrayList;
import java.util.Collections;

public class MyThread extends Thread{

   ArrayList<Integer> list = new ArrayList<>();

   public MyThread(ArrayList<Integer> list) {
           this.list = list;
   }
    public void run(){

       ArrayList<Integer> list1 = new ArrayList<>();

       int num  = 0;

       int sum = 0;
       while(true){
           synchronized (MyThread.class) {
               if(list.size() == 0){
                   System.out.println(getName() + "又产生了" + num + "个" + list1 + "大奖共计" + sum + "元，最高" + Collections.max(list1));
                   break;
               }else {
                   Collections.shuffle(list);
                   int prize = list.remove(0);
                   list1.add(prize);
                   sum = sum + prize;
                   num++;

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
