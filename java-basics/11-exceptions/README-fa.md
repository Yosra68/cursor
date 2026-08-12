# ۱۱ - مدیریت خطا (Exceptions)

## Exception چیست؟

وقتی در زمان **اجرا** (نه کامپایل) چیزی غیرمنتظره اتفاق بیفتد (مثل تقسیم بر صفر، یا دسترسی به اندیس نامعتبر
آرایه)، جاوا یک **Exception** "پرتاب" (throw) می‌کند. اگر آن را مدیریت نکنی، برنامه متوقف می‌شود (crash).

```java
int[] numbers = {1, 2, 3};
System.out.println(numbers[10]); // ArrayIndexOutOfBoundsException - برنامه متوقف می‌شود
```

## `try` / `catch` / `finally`

برای مدیریت (handle) کردن یک exception به‌جای متوقف شدن برنامه:

```java
try {
    int result = 10 / 0; // این خطا می‌دهد: ArithmeticException
    System.out.println(result); // این خط هرگز اجرا نمی‌شود
} catch (ArithmeticException e) {
    System.out.println("Error: " + e.getMessage());
} finally {
    System.out.println("This always runs, error or not");
}
```

- کد داخل `try` اجرا می‌شود؛ اگر خطایی رخ دهد، فوراً به `catch` می‌رود (بقیه‌ی کد داخل `try` اجرا نمی‌شود).
- `catch` نوع خاصی از exception را می‌گیرد. می‌توانی چند `catch` برای انواع مختلف داشته باشی.
- `finally` **همیشه** اجرا می‌شود، چه خطایی رخ دهد چه نه (مثلاً برای بستن فایل یا اتصال دیتابیس).

## Checked در مقابل Unchecked Exceptions

- **Unchecked** (مثل `RuntimeException`, `IllegalArgumentException`, `NullPointerException`) →
  کامپایلر مجبورت نمی‌کند آن‌ها را catch کنی.
- **Checked** (مثل `IOException`) → کامپایلر مجبورت می‌کند یا `try/catch` کنی یا با `throws` در امضای متد اعلام کنی.

```java
public void readFile(String path) throws IOException {
    // اگر این متد را صدا بزنی، باید یا try/catch کنی یا خودت هم throws بگذاری
}
```

## `throw` — خودت یک Exception بساز

```java
public void withdraw(double amount, double balance) {
    if (amount > balance) {
        throw new IllegalStateException("Insufficient funds");
    }
    // ...
}
```

این دقیقاً کاری است که در ماژول ۰۷ داخل `BankAccount.withdraw()` دیدیم.

## Custom Exception — ساختن نوع خطای مخصوص خودت

```java
class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
```

با `extends RuntimeException`، یک نوع exception جدید و معنادار می‌سازی. این خیلی رایج است در پروژه‌های واقعی
(و در پروژه‌ی نهایی `bdd-capstone` هم از همین الگو استفاده می‌کنیم).

## چرا این برای تست‌نویسی مهم است؟

در سناریوهای Gherkin زیاد می‌بینی: "**When** کاربر رمز اشتباه وارد می‌کند، **Then** پیام خطای X نمایش داده شود."
پیاده‌سازی این یعنی دقیقاً باید منتظر یک exception خاص باشی و پیامش را بررسی کنی — دقیقاً چیزی که در
این ماژول یاد گرفتی.

## اجرا و تمرین

```bash
javac *.java && java Example
```
