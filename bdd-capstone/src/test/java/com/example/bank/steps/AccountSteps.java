package com.example.bank.steps;

import com.example.bank.exception.InsufficientFundsException;
import com.example.bank.service.AccountService;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * هر متد این کلاس به یک خط از فایل account.feature وصل می‌شود (از طریق annotation های
 * @Given/@When/@Then و یک الگوی متن). AccountService از طریق constructor injection
 * توسط Spring تزریق می‌شود؛ همان مفهومی که در ماژول ۰۹ (اینترفیس/DI) و
 * docs/spring-and-di-fa.md خواندی.
 */
public class AccountSteps {

    private final AccountService accountService;
    private Exception caughtException;

    public AccountSteps(AccountService accountService) {
        this.accountService = accountService;
    }

    @Before
    public void resetStateBeforeEachScenario() {
        accountService.resetAllAccounts();
        caughtException = null;
    }

    @Given("an account {string} for {string} with an initial balance of {double}")
    public void anAccountForWithAnInitialBalanceOf(String accountId, String ownerName, double initialBalance) {
        accountService.openAccount(accountId, ownerName, initialBalance);
    }

    @When("{double} is deposited into account {string}")
    public void isDepositedIntoAccount(double amount, String accountId) {
        accountService.deposit(accountId, amount);
    }

    @When("{double} is withdrawn from account {string}")
    public void isWithdrawnFromAccount(double amount, String accountId) {
        try {
            accountService.withdraw(accountId, amount);
        } catch (InsufficientFundsException e) {
            this.caughtException = e;
        }
    }

    @Then("the balance of account {string} should be {double}")
    public void theBalanceOfAccountShouldBe(String accountId, double expectedBalance) {
        assertThat(accountService.getBalance(accountId)).isEqualTo(expectedBalance);
    }

    @Then("the withdrawal should fail with an insufficient funds error")
    public void theWithdrawalShouldFailWithAnInsufficientFundsError() {
        assertThat(caughtException).isInstanceOf(InsufficientFundsException.class);
    }
}
