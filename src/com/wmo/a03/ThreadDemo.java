package com.wmo.a03;


import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class ThreadDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        MyCall myCall = new MyCall();

        FutureTask<Integer> futureTask = new FutureTask<>(myCall);

        Thread thread = new Thread(futureTask);
        thread.start();

        System.out.println(futureTask.get());

    }
}
