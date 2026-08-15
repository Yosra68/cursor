package com.example.bank.service;

import com.example.bank.exception.AccountNotFoundException;
import com.example.bank.model.Account;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * با @Service، به Spring می‌گوییم این کلاس را خودش بسازد و نگه دارد (یک Spring Bean).
 * هرجای دیگری از پروژه (مثلاً در step definition های Cucumber) که این کلاس نیاز باشد،
 * Spring به‌جای ساختن دستی با "new"، همین یک نمونه‌ی مشترک را تزریق می‌کند.
 * توضیح کامل در docs/spring-and-di-fa.md
 */
@Service
public class AccountService {

    private final Map<String, Account> accounts = new ConcurrentHashMap<>();

    public Account openAccount(String id, String ownerName, double initialBalance) {
        Account account = new Account(id, ownerName, initialBalance);
        accounts.put(id, account);
        return account;
    }

    public Account getAccount(String id) {
        Account account = accounts.get(id);
        if (account == null) {
            throw new AccountNotFoundException("Account not found: " + id);
        }
        return account;
    }

    public void deposit(String id, double amount) {
        getAccount(id).deposit(amount);
    }

    public void withdraw(String id, double amount) {
        getAccount(id).withdraw(amount);
    }

    public double getBalance(String id) {
        return getAccount(id).getBalance();
    }

    /** بین سناریوهای مختلف تست، حساب‌های قبلی را پاک می‌کنیم تا تست‌ها روی هم اثر نگذارند. */
    public void resetAllAccounts() {
        accounts.clear();
    }
}
