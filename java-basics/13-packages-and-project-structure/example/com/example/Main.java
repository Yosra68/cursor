package com.example;

import com.example.bank.Account;
import com.example.bank.AccountService;

public class Main {
    public static void main(String[] args) {
        AccountService accountService = new AccountService();

        Account aliAccount = accountService.openAccount("Ali", 1000.0);
        aliAccount.deposit(500.0);

        Account found = accountService.findAccount("Ali");
        System.out.println(found.getOwnerName() + "'s balance: " + found.getBalance());
    }
}
