package com.telangana.scheme.core;

public class PrintNumbersWithThread {

    public static void main(String[] args) {

        Thread t = new Thread(() -> {
            for (int i = 1; i <= 1000; i++) {
                System.out.println(i + " - " + Thread.currentThread().getName());
            }
        });

        //t.start();
    }
}
