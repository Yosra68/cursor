# ۱۳ - پکیج‌بندی و ساختار پروژه‌ی واقعی

تا این‌جا هر مثال فقط یک یا چند فایل `.java` بدون **package** بود. اما در پروژه‌های واقعی (و در پروژه‌ی
نهایی `bdd-capstone`) کدها داخل **پکیج‌ها (packages)** سازمان‌دهی می‌شوند. این ماژول همان چیزی را یاد
می‌دهد که مستقیماً به ساختار پروژه‌ی Maven محل کارت مرتبط است.

## پکیج (Package) چیست؟

پکیج یک "پوشه‌ی منطقی" برای گروه‌بندی کلاس‌های مرتبط است — دقیقاً مثل پوشه‌بندی فایل‌ها در سیستم فایل.

```java
package com.example.bank;

public class Account {
    // ...
}
```

### قانون مهم: پکیج باید با ساختار پوشه مطابقت داشته باشد

اگر کلاس `Account` در پکیج `com.example.bank` است، فایلش **باید** در مسیر زیر باشد:

```
com/example/bank/Account.java
```

این یک قرارداد اجباری در جاواست، نه فقط یک سلیقه.

## `import` — استفاده از کلاس‌های پکیج دیگر

```java
package com.example;

import com.example.bank.Account; // یا import com.example.bank.*; برای همه‌ی کلاس‌های آن پکیج

public class Main {
    public static void main(String[] args) {
        Account account = new Account("Ali", 1000.0);
    }
}
```

اگر کلاسی در **همان پکیج** باشد، نیازی به `import` نیست.

## چرا پکیج مهم است؟

1. **جلوگیری از تصادم نام (name collision)**: می‌توانی دو کلاس هم‌نام `User` در دو پکیج مختلف داشته باشی.
2. **سازمان‌دهی منطقی**: کلاس‌های مرتبط با هم (مثلاً همه‌ی `model`ها، یا همه‌ی `service`ها) در یک‌جا هستند.
3. **کنترل دسترسی**: سطح دسترسی پیش‌فرض (بدون `public`/`private`) یعنی "فقط در همین پکیج" قابل‌دسترسی است.

## ساختار پوشه‌ی استاندارد Maven/Gradle — همان چیزی که در محل کار می‌بینی

```
my-project/
├── pom.xml                                  <- تنظیمات پروژه و dependency ها (Maven)
└── src/
    ├── main/
    │   └── java/
    │       └── com/example/bank/
    │           ├── Account.java
    │           └── AccountService.java      <- کد اصلی برنامه
    └── test/
        ├── java/
        │   └── com/example/bank/steps/
        │       └── AccountSteps.java         <- step definition های Cucumber
        └── resources/
            └── features/
                └── account.feature           <- فایل‌های Gherkin
```

- `src/main/java` → کد **اصلی** برنامه (چیزی که در Production اجرا می‌شود)
- `src/test/java` → کد **تست** (از جمله step definition های Cucumber)
- `src/test/resources/features` → فایل‌های `.feature` که به زبان Gherkin نوشته می‌شوند

این دقیقاً همان ساختاری است که در پروژه‌ی `bdd-capstone/` این مخزن هم می‌بینی!

## کامپایل و اجرای پروژه‌ی چند-پکیجی (بدون Maven)

در پوشه‌ی `example/` این ماژول، این دستورات را اجرا کن:

```bash
cd example
javac $(find . -name "*.java") -d out
java -cp out com.example.Main
```

توضیح:
- `find . -name "*.java"` → همه‌ی فایل‌های `.java` را پیدا می‌کند (چون چند فایل در چند پوشه‌ی مختلف داریم)
- `-d out` → فایل‌های کامپایل‌شده (`.class`) را داخل پوشه‌ی `out` و با همان ساختار پکیج قرار می‌دهد
- `java -cp out com.example.Main` → کلاس `Main` را از داخل پوشه‌ی `out` اجرا می‌کند
  (`com.example.Main` یعنی "کلاس Main در پکیج com.example")

## تمرین

پوشه‌ی `exercise/` را باز کن، طبق `// TODO` ها کدها را کامل کن، سپس با همان روش بالا کامپایل و اجرا کن.
