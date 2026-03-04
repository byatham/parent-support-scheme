package com.telangana.scheme.core;

public class MemoryLeakDemo {
    private static final java.util.List<Object> cache =
            new java.util.ArrayList<>();

    private static ThreadLocal<byte[]> local = new ThreadLocal<>();


    public static void main(String[] args) {
        while (true) {
            cache.add(new byte[1024 * 1024]);
            System.out.println("Added 1MB");
        }

    }
}
