package com.telangana.scheme.core;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PrintNumbersExecutor {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(25);

        for (int i = 1; i <= 10000; i++) {
            int number = i;
            executor.submit(() ->
                    System.out.println(number + " - " + Thread.currentThread().getName())
            );
        }

        executor.shutdown();
    }
}
