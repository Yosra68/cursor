# ۰۴ - حلقه‌ها (Loops)

## چرا حلقه؟

هر وقت بخواهی یک کار را چندبار تکرار کنی — مثلاً روی یک لیست از داده‌های تست پیمایش (iterate) کنی — از حلقه استفاده می‌کنی.

## `for` کلاسیک

وقتی از قبل می‌دانی چند بار باید تکرار شود (یا شمارنده لازم داری):

```java
for (int i = 0; i < 5; i++) {
    System.out.println("i = " + i);
}
```

سه بخش `for`:
1. **مقداردهی اولیه**: `int i = 0` (فقط یک‌بار اجرا می‌شود)
2. **شرط ادامه**: `i < 5` (قبل از هر تکرار بررسی می‌شود؛ اگر false شد، حلقه تمام می‌شود)
3. **به‌روزرسانی**: `i++` (بعد از هر تکرار اجرا می‌شود)

## `while`

وقتی نمی‌دانی از قبل چند بار باید تکرار شود، فقط یک شرط داری:

```java
int attempts = 0;
while (attempts < 3) {
    System.out.println("Attempt #" + attempts);
    attempts++;
}
```

شرط **قبل از** هر تکرار بررسی می‌شود. اگر از ابتدا false باشد، حلقه اصلاً اجرا نمی‌شود.

## `do-while`

مثل `while` اما شرط **بعد از** هر تکرار بررسی می‌شود، یعنی بدنه‌ی حلقه **حداقل یک‌بار** اجرا می‌شود:

```java
int attempts = 0;
do {
    System.out.println("Attempt #" + attempts);
    attempts++;
} while (attempts < 3);
```

## `for-each` — پیمایش روی مجموعه‌ها

این نوع حلقه، پرکاربردترین نوع در کدهای واقعی است (مخصوصاً وقتی با لیست‌ها کار می‌کنی، مثل ماژول ۱۰):

```java
String[] browsers = {"Chrome", "Firefox", "Safari"};

for (String browser : browsers) {
    System.out.println("Testing on: " + browser);
}
```

می‌خوانیمش: "برای هر `browser` در `browsers`".

## `break` و `continue`

- `break` → فوراً از حلقه خارج می‌شود.
- `continue` → این تکرار را متوقف می‌کند و به تکرار بعدی می‌رود (بدون خروج کامل از حلقه).

```java
for (int i = 0; i < 10; i++) {
    if (i == 3) {
        continue; // از عدد 3 رد می‌شود
    }
    if (i == 6) {
        break; // در عدد 6 کاملاً از حلقه خارج می‌شود
    }
    System.out.println(i);
}
// خروجی: 0 1 2 4 5
```

## اجرا و تمرین

```bash
javac Example.java && java Example
```
