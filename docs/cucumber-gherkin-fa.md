# 🥒 راهنمای مفهومی Cucumber و Gherkin

## BDD چیست؟

**Behavior-Driven Development (BDD)** یک رویکرد است که در آن رفتار مورد انتظار یک سیستم، با جمله‌های
**قابل‌فهم برای همه** (نه فقط برنامه‌نویس‌ها — مدیر محصول، تست‌نویس، تحلیل‌گر کسب‌وکار) نوشته می‌شود.
**Gherkin** زبانی است که این جمله‌ها را ساختارمند می‌کند، و **Cucumber** ابزاری است که این جمله‌ها را
به کد جاوای اجراشونده وصل می‌کند.

## ساختار یک فایل `.feature`

```gherkin
Feature: Bank account management
  As a bank customer
  I want to deposit and withdraw money
  So that I can manage the balance of my account

  Background:
    Given an account "acc-1" for "Ali" with an initial balance of 1000.0

  Scenario: Successful deposit increases the balance
    When 500.0 is deposited into account "acc-1"
    Then the balance of account "acc-1" should be 1500.0
```

### اجزای اصلی

| کلیدواژه | نقش |
|----------|-----|
| `Feature` | عنوان کلی و توضیح یک قابلیت. متن زیر آن (As a.../I want.../So that...) فقط توضیحی است، Cucumber آن را اجرا نمی‌کند. |
| `Background` | مراحلی که **قبل از هر Scenario** در همان فایل تکرار می‌شوند (برای جلوگیری از تکرار کد). |
| `Scenario` | یک سناریوی تست مشخص، با چند خط `Given`/`When`/`Then`. |
| `Given` | وضعیت اولیه (Arrange) — "فرض کن این شرایط برقرار است". |
| `When` | عملی که انجام می‌شود (Act) — "وقتی این اتفاق افتاد". |
| `Then` | نتیجه‌ی مورد انتظار (Assert) — "باید این اتفاق بیفتد". |
| `And` / `But` | برای زنجیره کردن چند `Given`/`When`/`Then` پشت‌سرهم، بدون تکرار کلیدواژه. |

> نکته: Cucumber از نظر منطقی فرقی بین `Given`/`When`/`Then`/`And`/`But` نمی‌گذارد؛ همه یک step
> محسوب می‌شوند. این کلیدواژه‌ها فقط برای **خوانایی انسانی** هستند.

## `Scenario Outline` — یک سناریو با چند دیتای مختلف

وقتی همان سناریو را می‌خواهی با ورودی‌های مختلف تکرار کنی:

```gherkin
Scenario Outline: Several deposits change the balance correctly
  When <amount> is deposited into account "acc-1"
  Then the balance of account "acc-1" should be <expectedBalance>

  Examples:
    | amount | expectedBalance |
    | 100.0  | 1100.0          |
    | 250.5  | 1250.5          |
```

این معادل نوشتن دو `Scenario` جداست، اما تکرار کد را کم می‌کند (شبیه به پارامتری کردن تست‌ها).

## چطور یک خط Gherkin به متد جاوا وصل می‌شود؟

Cucumber متن هر step را با یک **الگو (pattern)** در annotation های `@Given`/`@When`/`@Then` مطابقت
می‌دهد. رایج‌ترین روش، **Cucumber Expressions** است:

```gherkin
When 500.0 is deposited into account "acc-1"
```

```java
@When("{double} is deposited into account {string}")
public void isDepositedIntoAccount(double amount, String accountId) {
    accountService.deposit(accountId, amount);
}
```

- `{string}` → هر چیزی داخل `"..."` را به‌عنوان `String` پاس می‌دهد.
- `{double}` → یک عدد اعشاری را به‌عنوان `double` پاس می‌دهد.
- انواع دیگر: `{int}`, `{word}` و می‌توانی خودت هم Custom Parameter Type تعریف کنی.

**ترتیب پارامترها در متد جاوا، دقیقاً به همان ترتیبی است که `{...}`ها در متن step ظاهر شده‌اند.**

## اجرای Hook ها (`@Before` / `@After`)

می‌توانی کدی بنویسی که **قبل یا بعد از هر Scenario** اجرا شود (مثلاً برای پاک کردن داده‌های تست):

```java
@Before
public void resetStateBeforeEachScenario() {
    accountService.resetAllAccounts();
}
```

این دقیقاً همان چیزی است که در `AccountSteps.java` پروژه‌ی `bdd-capstone` می‌بینی؛ بدون آن، حساب‌های
ساخته‌شده در یک سناریو، در سناریوی بعدی هم باقی می‌ماندند و تست‌ها روی هم اثر می‌گذاشتند.

## اجرای تست‌ها با JUnit 5 Platform

در پروژه‌های امروزی، Cucumber از طریق یک "موتور" (`TestEngine`) به JUnit 5 Platform وصل می‌شود:

```java
@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")                 // کجا فایل‌های .feature هستند
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.example.bank") // کجا step definition ها هستند
public class RunCucumberTest {
}
```

با `mvn test`، Maven این کلاس را به‌عنوان یک تست معمولی JUnit اجرا می‌کند، اما داخلش موتور Cucumber
فایل‌های Gherkin را می‌خواند و اجرا می‌کند.

## چرا این رویکرد ارزشمند است؟

1. **زبان مشترک**: مدیر محصول، تحلیل‌گر و برنامه‌نویس همه سناریو را به یک زبان می‌فهمند.
2. **مستندسازی زنده**: فایل `.feature` هم مستند رفتار سیستم است، هم تست خودکار — همیشه به‌روز است
   (چون اگر رفتار سیستم تغییر کند و سناریو به‌روز نشود، تست fail می‌شود).
3. **جداسازی "چه" از "چگونه"**: فایل `.feature` توصیف می‌کند **چه** چیزی باید اتفاق بیفتد؛ step definition
   جاوا توصیف می‌کند **چگونه** آن را بررسی/اجرا کنیم.
