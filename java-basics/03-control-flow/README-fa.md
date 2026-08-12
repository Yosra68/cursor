# ۰۳ - ساختارهای شرطی (Control Flow)

## `if` / `else if` / `else`

این دقیقاً همان منطقی است که در ذهنت هنگام نوشتن یک سناریوی Gherkin هم وجود دارد:
"**اگر** فلان شرط برقرار بود، این کار را کن، **در غیر این صورت** آن کار را کن."

```java
int score = 75;

if (score >= 90) {
    System.out.println("Grade: A");
} else if (score >= 70) {
    System.out.println("Grade: B");
} else {
    System.out.println("Grade: C");
}
```

### قوانین مهم

- شرط داخل `if` باید یک `boolean` باشد (یا عبارتی که به `boolean` تبدیل شود).
- می‌توانی هر تعداد `else if` بگذاری.
- `else` اختیاری است.
- شرط‌ها **به ترتیب از بالا به پایین** بررسی می‌شوند و به محض برقرار شدن یکی، بقیه چک نمی‌شوند.

## `switch`

وقتی می‌خواهی یک متغیر را با چند مقدار مشخص مقایسه کنی، `switch` می‌تواند خواناتر از چند `else if` باشد:

```java
String day = "MONDAY";

switch (day) {
    case "SATURDAY":
    case "SUNDAY":
        System.out.println("تعطیل است");
        break;
    default:
        System.out.println("روز کاری است");
        break;
}
```

نکته: فراموش نکردن `break` بسیار مهم است؛ وگرنه اجرا به `case` بعدی هم "سقوط" می‌کند (fall-through).

### سینتکس مدرن‌تر (Java 14+): `switch expression`

```java
String dayType = switch (day) {
    case "SATURDAY", "SUNDAY" -> "تعطیل";
    default -> "کاری";
};
```

این سینتکس جدیدتر، خواناتر است و نیازی به `break` ندارد. در کدهای جاوای امروزی زیاد دیده می‌شود.

## عملگر شرطی سه‌تایی (Ternary)

یک میان‌بر برای `if/else` ساده:

```java
int age = 20;
String category = (age >= 18) ? "Adult" : "Minor";
```

معادل است با:

```java
String category;
if (age >= 18) {
    category = "Adult";
} else {
    category = "Minor";
}
```

## اجرا و تمرین

```bash
javac Example.java && java Example
```
