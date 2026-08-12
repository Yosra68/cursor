# ۰۷ - برنامه‌نویسی شیءگرا: کلاس و شیء (Class & Object)

این مهم‌ترین ماژول تا این‌جاست. جاوا یک زبان **شیءگرا (Object-Oriented)** است؛ یعنی تقریباً هر چیزی
(حتی برنامه‌ای که در ماژول ۰۰ نوشتی) داخل یک **کلاس** تعریف می‌شود. کدهای Spring، Cucumber step definition ها،
همه‌شان کلاس هستند.

## کلاس (Class) در مقابل شیء (Object)

- **کلاس** یک "قالب" یا "نقشه" است. مثلاً کلاس `BankAccount` می‌گوید یک حساب بانکی چه چیزهایی دارد
  (موجودی، صاحب حساب) و چه کارهایی می‌تواند بکند (واریز، برداشت).
- **شیء (object / instance)** یک نمونه‌ی واقعی ساخته‌شده از آن قالب است. می‌توانی چندین شیء از یک کلاس بسازی،
  هرکدام با مقادیر خودشان.

```java
public class BankAccount {
    // فیلدها (state) — داده‌هایی که هر شیء نگه می‌دارد
    private String ownerName;
    private double balance;

    // سازنده (constructor) — وقتی شیء جدید ساخته می‌شود، اجرا می‌شود
    public BankAccount(String ownerName, double initialBalance) {
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    // متدها (behavior) — کارهایی که شیء می‌تواند انجام دهد
    public void deposit(double amount) {
        this.balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}
```

### ساختن شیء (Instantiation)

```java
BankAccount aliAccount = new BankAccount("Ali", 1000.0);
aliAccount.deposit(500.0);
System.out.println(aliAccount.getBalance()); // 1500.0

BankAccount saraAccount = new BankAccount("Sara", 2000.0);
// aliAccount و saraAccount کاملاً مستقل‌اند، هرکدام state خودشان را دارند
```

## `this`

`this` به "همین شیء فعلی" اشاره می‌کند. وقتی نام پارامتر با نام فیلد یکی است، از `this` برای
تشخیص فیلد کلاس (نه پارامتر متد) استفاده می‌کنیم:

```java
public BankAccount(String ownerName, double initialBalance) {
    this.ownerName = ownerName;   // this.ownerName = فیلد کلاس, ownerName = پارامتر ورودی
    this.balance = initialBalance;
}
```

## سطوح دسترسی (Access Modifiers) و Encapsulation

- `private` → فقط داخل همین کلاس قابل‌دسترسی است.
- `public` → از هرجایی قابل‌دسترسی است.

**Encapsulation** یعنی فیلدهای کلاس را `private` می‌کنیم تا کسی مستقیم آن‌ها را دستکاری نکند، و به‌جایش
متدهای `public` (به نام **getter** و **setter**) می‌سازیم که کنترل‌شده به داده دسترسی بدهند:

```java
private double balance; // کسی از بیرون مستقیم نمی‌تواند balance را تغییر دهد

public double getBalance() {           // getter
    return balance;
}

public void deposit(double amount) {   // به‌جای setter مستقیم، یک متد با منطق کنترل‌شده
    if (amount <= 0) {
        throw new IllegalArgumentException("Amount must be positive");
    }
    this.balance += amount;
}
```

چرا این کار مهم است؟ چون می‌توانیم قوانین کسب‌وکار (business rules) را داخل متد کنترل کنیم — مثلاً
جلوگیری از واریز مقدار منفی — به‌جای اینکه هرکسی بتواند مستقیماً `balance` را هرچه دلش خواست تغییر دهد.

## `static` در مقابل غیر `static`

- فیلد/متد `static` → متعلق به **خود کلاس** است، نه یک شیء خاص. با `ClassName.member` صدا زده می‌شود.
- فیلد/متد غیر `static` (به آن‌ها **instance member** می‌گویند) → متعلق به **هر شیء** است؛ هر شیء
  مقدار خودش را دارد.

```java
public class Counter {
    private static int totalCountersCreated = 0; // مشترک بین همه‌ی اشیاء
    private int id;                               // مخصوص هر شیء

    public Counter() {
        totalCountersCreated++;
        this.id = totalCountersCreated;
    }
}
```

## چرا این برای تو مهم است؟

در پروژه‌ی Cucumber+Spring محل کارت، step definition class ها هم دقیقاً همین ساختار را دارند:
یک کلاس با فیلدهایی که سرویس‌های تزریق‌شده (injected) را نگه می‌دارند، و متدهایی که هر step را پیاده‌سازی می‌کنند.

## اجرا و تمرین

چون این ماژول چند کلاس دارد، همه را با هم کامپایل کن:

```bash
javac *.java && java Example
```
