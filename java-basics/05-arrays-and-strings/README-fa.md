# ۰۵ - آرایه‌ها و رشته‌ها

## آرایه (Array) چیست؟

آرایه یک ساختار **با اندازه‌ی ثابت** است که چند مقدار از **یک نوع مشخص** را نگه می‌دارد.

```java
int[] numbers = {10, 20, 30};      // تعریف با مقدار اولیه
String[] names = new String[3];    // تعریف با اندازه‌ی مشخص (مقدارهای اولیه: null)
names[0] = "Ali";
```

- اندیس (index) آرایه از **صفر** شروع می‌شود.
- `array.length` تعداد عضوهای آرایه را برمی‌گرداند (بدون پرانتز؛ چون یک فیلد است، نه متد).
- دسترسی به اندیسی خارج از محدوده (مثلاً `numbers[10]` وقتی فقط ۳ عضو دارد) باعث خطای
  `ArrayIndexOutOfBoundsException` در زمان اجرا می‌شود (بیشتر در ماژول ۱۱ درباره‌ی exception ها می‌خوانیم).

### محدودیت آرایه

اندازه‌ی آرایه بعد از ساختنش **قابل تغییر نیست**. اگر نیاز داری موقع اجرای برنامه عضو اضافه/کم کنی،
باید از `ArrayList` استفاده کنی (ماژول ۱۰ - Collections).

## رشته (String)

`String` در جاوا **immutable** است؛ یعنی وقتی یک `String` ساخته شد، دیگر تغییر نمی‌کند. متدهایی مثل
`.toUpperCase()` یک `String` **جدید** برمی‌گردانند، رشته‌ی اصلی را تغییر نمی‌دهند.

```java
String text = "Hello Cucumber";

System.out.println(text.length());          // 14 -> تعداد کاراکترها
System.out.println(text.toUpperCase());      // "HELLO CUCUMBER"
System.out.println(text.toLowerCase());      // "hello cucumber"
System.out.println(text.contains("Cucu"));   // true
System.out.println(text.replace("Hello", "Hi")); // "Hi Cucumber"
System.out.println(text.trim());             // حذف فاصله‌های ابتدا/انتهای رشته
System.out.println(text.split(" ").length);  // تبدیل به آرایه‌ای از کلمات -> 2
System.out.println(text.substring(0, 5));    // "Hello" (از اندیس 0 تا قبل از 5)
```

### مقایسه‌ی رشته‌ها (یادآوری از ماژول ۰۲)

```java
"abc".equals("abc")         // true - همیشه این را استفاده کن
"abc".equalsIgnoreCase("ABC") // true - بدون توجه به حروف بزرگ/کوچک
```

### String Formatting

```java
String message = String.format("User %s has %d points", "Ali", 100);
// یا با text block در جاوای مدرن، یا با + برای رشته‌های ساده
String message2 = "User " + "Ali" + " has " + 100 + " points";
```

این خیلی شبیه به کاری است که در پیام‌های خطای Assertion در تست‌ها می‌نویسی.

## اجرا و تمرین

```bash
javac Example.java && java Example
```
