package com.telangana.scheme.core;

public class PrintNumbersMultiThread {

    public static void main(String[] args) {

        int max = 1000;
        int threads = 5;
        int chunk = max / threads;

        for (int t = 0; t < threads; t++) {
            int start = t * chunk + 1;
            int end = (t + 1) * chunk;

            Thread thread = new Thread(() -> {
                for (int i = start; i <= end; i++) {
                    System.out.println(i + " - " + Thread.currentThread().getName());
                }
            });

            thread.start();
        }
    }
}

