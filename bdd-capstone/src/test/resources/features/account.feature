Feature: Bank account management
  As a bank customer
  I want to deposit and withdraw money
  So that I can manage the balance of my account

  Background:
    Given an account "acc-1" for "Ali" with an initial balance of 1000.0

  Scenario: Successful deposit increases the balance
    When 500.0 is deposited into account "acc-1"
    Then the balance of account "acc-1" should be 1500.0

  Scenario: Successful withdrawal decreases the balance
    When 300.0 is withdrawn from account "acc-1"
    Then the balance of account "acc-1" should be 700.0

  Scenario: Withdrawal fails when funds are insufficient
    When 5000.0 is withdrawn from account "acc-1"
    Then the withdrawal should fail with an insufficient funds error

  Scenario Outline: Several deposits change the balance correctly
    When <amount> is deposited into account "acc-1"
    Then the balance of account "acc-1" should be <expectedBalance>

    Examples:
      | amount | expectedBalance |
      | 100.0  | 1100.0          |
      | 250.5  | 1250.5          |
