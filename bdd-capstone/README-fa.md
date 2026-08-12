# 🥒 پروژه‌ی پایانی: Spring + Cucumber + Gherkin

این پروژه یک سرویس ساده‌ی **مدیریت حساب بانکی** است که با **Spring** نوشته شده و با **Cucumber**
و سناریوهای **Gherkin** تست می‌شود — دقیقاً همان ترکیب تکنولوژی که در محل کارت با آن سر و کار داری.

> پیش‌نیاز: قبل از این پروژه، حداقل ماژول‌های ۰۷ (کلاس/شیء)، ۰۹ (اینترفیس) و ۱۳ (پکیج‌بندی) از
> `java-basics/` را کامل کرده باشی.

## 🗂️ ساختار پروژه

```
bdd-capstone/
├── pom.xml                                          <- تنظیمات Maven و dependency ها
└── src/
    ├── main/java/com/example/bank/
    │   ├── BankApplication.java                     <- نقطه‌ی شروع Spring Boot
    │   ├── model/Account.java                       <- کلاس حساب بانکی (POJO معمولی)
    │   ├── service/AccountService.java              <- سرویس Spring (@Service)
    │   └── exception/
    │       ├── AccountNotFoundException.java
    │       └── InsufficientFundsException.java
    └── test/
        ├── java/com/example/bank/
        │   ├── cucumber/
        │   │   ├── CucumberSpringConfiguration.java <- پل بین Cucumber و Spring
        │   │   └── RunCucumberTest.java              <- نقطه‌ی شروع اجرای تست‌ها
        │   └── steps/AccountSteps.java                <- step definition ها
        └── resources/features/account.feature         <- سناریوهای Gherkin
```

## ▶️ اجرای تست‌ها

```bash
cd bdd-capstone
mvn test
```

باید خروجی مشابه این را ببینی (رنگی و با تیک سبز کنار هر step):

```
Scenario: Successful deposit increases the balance
  ✔ Given an account "acc-1" for "Ali" with an initial balance of 1000.0
  ✔ When 500.0 is deposited into account "acc-1"
  ✔ Then the balance of account "acc-1" should be 1500.0
...
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
```

## 🔍 چطور همه‌چیز به هم وصل می‌شود؟

1. **`account.feature`** به زبان Gherkin سناریوها را توصیف می‌کند (چه چیزی باید تست شود).
   جزئیات کامل Gherkin: [`docs/cucumber-gherkin-fa.md`](../docs/cucumber-gherkin-fa.md)

2. **Cucumber** هر خط از فایل `.feature` را با یک متد جاوا در `AccountSteps.java` که با
   `@Given`/`@When`/`@Then` علامت‌گذاری شده match می‌کند. مقادیری مثل `{string}` و `{double}`
   در متن سناریو، به‌عنوان پارامتر به متد جاوا پاس داده می‌شوند.

   ```gherkin
   When 500.0 is deposited into account "acc-1"
   ```
   ```java
   @When("{double} is deposited into account {string}")
   public void isDepositedIntoAccount(double amount, String accountId) { ... }
   ```

3. **`AccountSteps`** به یک `AccountService` نیاز دارد. به‌جای این‌که خودش با `new AccountService()`
   بسازدش، آن را در **سازنده (constructor)** می‌خواهد:

   ```java
   public AccountSteps(AccountService accountService) {
       this.accountService = accountService;
   }
   ```

4. **`CucumberSpringConfiguration`** به cucumber-spring می‌گوید از `BankApplication` (کلاس اصلی
   Spring Boot) یک `ApplicationContext` بسازد. وقتی Cucumber می‌خواهد یک نمونه از `AccountSteps`
   بسازد، به‌جای صدا زدن مستقیم `new AccountSteps(...)`، از Spring می‌خواهد این کار را بکند —
   و Spring به‌طور خودکار `AccountService` را (چون با `@Service` علامت‌گذاری شده) پیدا کرده و به
   سازنده تزریق می‌کند. این یعنی **Dependency Injection**.
   جزئیات کامل: [`docs/spring-and-di-fa.md`](../docs/spring-and-di-fa.md)

5. **`RunCucumberTest`** با annotation های `@Suite` به JUnit 5 Platform می‌گوید کجا فایل‌های
   `.feature` را پیدا کند (`@SelectPackages("features")`) و کجا step definition ها هستند
   (`GLUE_PROPERTY_NAME` روی `com.example.bank`). وقتی `mvn test` را می‌زنی، همین کلاس اجرا می‌شود.

## 🧪 تمرین: خودت یک سناریوی جدید اضافه کن

حالا که فهمیدی همه‌چیز چطور به هم وصل است، نوبت توست:

1. یک `Scenario` جدید در `account.feature` بنویس، مثلاً:
   - انتقال وجه بین دو حساب (Transfer)
   - تلاش برای دسترسی به یک حساب که وجود ندارد (باید `AccountNotFoundException` بدهد)
   - واریز مقدار منفی یا صفر (باید خطا بدهد)

2. اگر step جدیدی نوشتی که هنوز پیاده‌سازی نشده، وقتی `mvn test` را اجرا کنی، Cucumber خودش
   **پیشنهاد امضای متد جاوا** را در خروجی ترمینال چاپ می‌کند! فقط کافی است آن را کپی کنی و
   داخل `AccountSteps.java` (یا یک کلاس step جدید) پیاده‌سازی‌اش کنی.

3. اگر لازم شد منطق جدیدی به `AccountService` یا `Account` اضافه کنی (مثل متد `transfer`)،
   دقیقاً مثل ماژول‌های ۰۷ و ۱۱ (OOP و Exception) عمل کن.

## 💡 نکته‌ی پایانی

اگر تا این‌جا رسیدی و همه‌چیز برایت روشن بود، یعنی الان می‌توانی با اطمینان بیشتری وارد کدهای واقعی
پروژه‌ی محل کارت شوی. اگر جایی گیر کردی، به همان ماژول مرتبط در `java-basics/` برگرد و دوباره
تمرین کن — یادگیری جاوا و Spring/Cucumber یک مسیر خطی نیست، رفت‌وبرگشت بین مفاهیم کاملاً طبیعی است.
