package com.example.bank;

import java.util.HashMap;
import java.util.Map;

public class AccountService {
    // نگه‌داری حساب‌ها بر اساس نام صاحب حساب (ماژول ۱۰ - Map را یادت هست؟)
    private Map<String, Account> accounts = new HashMap<>();

    public Account openAccount(String ownerName, double initialBalance) {
        Account account = new Account(ownerName, initialBalance);
        accounts.put(ownerName, account);
        return account;
    }

    public Account findAccount(String ownerName) {
        return accounts.get(ownerName);
    }
}
