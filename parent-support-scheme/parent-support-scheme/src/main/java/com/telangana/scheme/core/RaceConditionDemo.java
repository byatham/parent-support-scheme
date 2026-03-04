package com.telangana.scheme.core;

public class RaceConditionDemo {

    static class BankAccount {
        private int balance = 0;

        public void deposit(int amount) {
            int temp = balance;
            temp = temp + amount;

            try { Thread.sleep(1); } catch (Exception e) {}

            balance = temp;
        }

        public int getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) throws InterruptedException {

        BankAccount account = new BankAccount();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                account.deposit(1);
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance: " + account.getBalance());
    }
}
