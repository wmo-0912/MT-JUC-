package com.wmo.a08blockingqueue;

import java.util.concurrent.locks.ReentrantLock;

public class Printer {
    static int COUNT = 0;

    static ReentrantLock LOCK = new ReentrantLock();
}
