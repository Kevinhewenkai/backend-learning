package com.example;

public class Account {
    public int balance;
    public int id;

    public Account(int id) {
        this.id = id;
    }

    public int addBalance(int amount) {
        if (amount <= 0 ) {
            throw new IllegalArgumentException("Wrong amount %d\n".formatted(amount));
        }

        this.balance += amount;

        return this.balance;
    }
}
