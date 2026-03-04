package com.telangana.scheme.core;

import java.util.concurrent.CompletableFuture;

public class TestSample {

    public static void main(String[] args) {

        CompletableFuture.supplyAsync(() -> "hello")
                .thenApply(s -> s.toUpperCase())
                .thenApplyAsync(s -> s + "!")
                .thenAccept(s -> System.out.println(s))
                .thenRun(() -> System.out.println("All done"));
    }
}
