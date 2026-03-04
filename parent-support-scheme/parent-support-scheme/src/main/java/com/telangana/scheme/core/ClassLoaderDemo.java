package com.telangana.scheme.core;

public class ClassLoaderDemo {

    public static void main(String[] args) {

        // Application class
       /* System.out.println("ClassLoaderDemo -> " +
                ClassLoaderDemo.class.getClassLoader());*/

        // JDK class
        System.out.println("String -> " +
                String.class.getClassLoader());

        // Platform class
        System.out.println("java.sql.Driver -> " +
                java.sql.Driver.class.getClassLoader());

        // Context class loader
        System.out.println("Context ClassLoader -> " +
                Thread.currentThread().getContextClassLoader());
    }
}
