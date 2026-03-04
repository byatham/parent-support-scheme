package com.telangana.scheme.core;

public class SynchronizedReentrantTest {

    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }


}
