package com.telangana.scheme.core;

import java.util.concurrent.locks.ReentrantLock;

public class BankReentrantTest {

        private double balance = 1000;
        private ReentrantLock lock = new ReentrantLock();

        public void withdraw(double amount) {

            lock.lock();

            try {
                if(balance >= amount) {
                    balance -= amount;
                    System.out.println(Thread.currentThread().getName()
                            + " withdrew " + amount);
                }
            } finally {
                lock.unlock();
            }
        }

    public static void main(String[] args) {

        BankReentrantTest bt=new BankReentrantTest();

        bt.withdraw(200);

    }
    }

