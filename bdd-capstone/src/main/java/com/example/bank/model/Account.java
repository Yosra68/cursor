package com.example.bank.model;

import com.example.bank.exception.InsufficientFundsException;

/**
 * این کلاس معمولی جاوا (POJO) است، نه یک Spring Bean. Spring فقط چیزهایی مثل
 * AccountService را مدیریت می‌کند؛ هر Account صرفاً یک شیء ساده با داده و منطق مربوط به خودش است.
 */
public class Account {
    private final String id;
    private final String ownerName;
    private double balance;

    public Account(String id, String ownerName, double balance) {
        this.id = id;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }
        if (amount > this.balance) {
            throw new InsufficientFundsException(
                    "Account " + id + " has insufficient funds: balance=" + balance + ", requested=" + amount);
        }
        this.balance -= amount;
    }

    public String getId() {
        return id;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }
}
