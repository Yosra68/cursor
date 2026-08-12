# ۱۰ - کالکشن‌ها (Collections)

در ماژول ۰۵ با آرایه (Array) آشنا شدیم، اما آرایه اندازه‌ی ثابتی دارد. **Collections Framework**
جاوا مجموعه‌ای از ساختارهای داده‌ی **قابل‌تغییر اندازه** ارائه می‌دهد که در کد واقعی (از جمله در
step definition های Cucumber) خیلی بیشتر از آرایه استفاده می‌شوند.

## `List` — لیست ترتیبی با امکان تکرار

پرکاربردترین کالکشن. عناصر به ترتیب ورود نگه‌داری می‌شوند و می‌توانند تکراری باشند.

```java
import java.util.List;
import java.util.ArrayList;

List<String> browsers = new ArrayList<>();
browsers.add("Chrome");
browsers.add("Firefox");
browsers.add("Chrome"); // تکرار مجاز است

System.out.println(browsers.size());       // 3
System.out.println(browsers.get(0));        // "Chrome"
browsers.remove("Firefox");
System.out.println(browsers.contains("Chrome")); // true

for (String browser : browsers) {
    System.out.println(browser);
}
```

- `List<String>` → یک نوع **generic** است (بیشتر در ماژول ۱۲ توضیح می‌دهیم). یعنی این لیست فقط `String` نگه می‌دارد.
  اگر بخواهی `browsers.add(5)` بنویسی، کامپایلر خطا می‌دهد — این از باگ‌های زمان اجرا جلوگیری می‌کند.
- `List` یک **اینترفیس** است؛ `ArrayList` یکی از implementation های رایج آن است (یادت باشد ماژول ۰۹!).

## `Map` — جفت‌های کلید-مقدار

```java
import java.util.Map;
import java.util.HashMap;

Map<String, Integer> scoresByUser = new HashMap<>();
scoresByUser.put("Ali", 90);
scoresByUser.put("Sara", 85);

System.out.println(scoresByUser.get("Ali"));         // 90
System.out.println(scoresByUser.containsKey("Reza")); // false
System.out.println(scoresByUser.getOrDefault("Reza", 0)); // 0 (چون کلید وجود ندارد)

for (Map.Entry<String, Integer> entry : scoresByUser.entrySet()) {
    System.out.println(entry.getKey() + " -> " + entry.getValue());
}
```

`Map` خیلی شبیه به دیکشنری/آبجکت در زبان‌های دیگر است. برای نگه‌داری داده‌هایی که با یک "کلید" پیدا می‌شوند
عالی است — مثلاً نگه‌داری حساب‌های بانکی بر اساس شناسه‌ی حساب (که در پروژه‌ی نهایی `bdd-capstone` هم می‌بینی).

## `Set` — مجموعه‌ی بدون تکرار

```java
import java.util.Set;
import java.util.HashSet;

Set<String> uniqueTags = new HashSet<>();
uniqueTags.add("smoke");
uniqueTags.add("regression");
uniqueTags.add("smoke"); // این نادیده گرفته می‌شود، چون تکراری است

System.out.println(uniqueTags.size()); // 2
```

## کدام یک را استفاده کنم؟

| نیاز | استفاده کن |
|------|-------------|
| ترتیب مهم است، تکرار مجاز است | `List` |
| می‌خوای با یک "کلید" به مقدار برسی | `Map` |
| فقط می‌خوای مطمئن باشی هیچ مقدار تکراری نیست | `Set` |

## اجرا و تمرین

```bash
javac Example.java && java Example
```
