# ۰۶ - متدها (Methods)

## متد چیست؟

متد یک بلوک کد است که یک کار مشخص انجام می‌دهد و می‌تواند از جاهای مختلف برنامه صدا زده (call) شود.
این دقیقاً همان چیزی است که یک **step definition** در Cucumber هم هست: یک متد جاوا که وقتی یک خط از
سناریوی Gherkin با آن match شود، اجرا می‌گردد.

```java
public static int add(int a, int b) {
    return a + b;
}
```

### تشریح اجزا

- `public` → سطح دسترسی (چه کسی می‌تواند این متد را صدا بزند). بیشتر در ماژول ۰۷.
- `static` → یعنی نیازی به ساختن شیء از کلاس نیست تا این متد را صدا بزنیم.
- `int` (قبل از نام متد) → **نوع مقدار بازگشتی**. اگر متد چیزی برنمی‌گرداند، اینجا `void` می‌نویسیم.
- `add` → نام متد.
- `(int a, int b)` → **پارامترها**: ورودی‌هایی که متد از فراخوان (caller) می‌گیرد.
- `return a + b;` → مقدار بازگشتی. متدی که `void` نیست، **باید** یک مقدار return کند.

### صدا زدن (فراخوانی) متد

```java
int result = add(3, 5); // result = 8
```

## متد بدون مقدار بازگشتی (`void`)

```java
public static void printWelcomeMessage(String userName) {
    System.out.println("Welcome, " + userName + "!");
}
```

اینجا چیزی return نمی‌شود، فقط یک کار (چاپ کردن) انجام می‌شود.

## Overloading (چند متد هم‌نام با پارامترهای متفاوت)

می‌توانی چند متد **هم‌نام** داشته باشی، به‌شرطی که **تعداد یا نوع پارامترهایشان فرق کند**:

```java
public static int add(int a, int b) {
    return a + b;
}

public static double add(double a, double b) {
    return a + b;
}

public static int add(int a, int b, int c) {
    return a + b + c;
}
```

جاوا بر اساس آرگومان‌هایی که موقع صدا زدن می‌دهی، تشخیص می‌دهد کدام نسخه را اجرا کند.

## چرا متدها مهم‌اند؟

1. **جلوگیری از تکرار کد (DRY - Don't Repeat Yourself)**: یک بار منطق را می‌نویسی، هرجا لازم شد صدا می‌زنی.
2. **خوانایی**: به‌جای یک بلوک بزرگ کد، اسم‌های معنادار مثل `calculateTotalPrice()` می‌بینی.
3. **تست‌پذیری**: هر متد را می‌توان جدا تست کرد (این پایه‌ی unit testing است).

این دقیقاً چیزی است که در step definition های Cucumber می‌بینی؛ هر step یک متد است:

```java
@When("کاربر مبلغ {int} تومان واریز می‌کند")
public void depositAmount(int amount) {
    accountService.deposit(accountId, amount);
}
```

## اجرا و تمرین

```bash
javac Example.java && java Example
```
