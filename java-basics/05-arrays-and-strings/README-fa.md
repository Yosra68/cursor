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

### فرق `String str = "";` با `String str = null;`

این یکی از رایج‌ترین منابع باگ در جاواست، پس خوب دقت کن:

| | `String str = "";` | `String str = null;` |
|---|---|---|
| یعنی چه؟ | یک شیء `String` **واقعی** وجود دارد، ولی هیچ کاراکتری داخلش نیست (رشته‌ی خالی) | `str` اصلاً به هیچ شیءای اشاره نمی‌کند (یادت هست ماژول ۰۷: پیش‌فرض Object ها `null` است) |
| `str.length()` | `0` (کار می‌کند، چون شیء واقعی وجود دارد) | **`NullPointerException`** (خطا در زمان اجرا؛ نمی‌شود روی "هیچ‌چیز" متد صدا زد) |
| `str.equals("")` | `true` | **`NullPointerException`** |
| `str == null` | `false` | `true` |

```java
String empty = "";
String nullStr = null;

System.out.println(empty.length());     // 0  -> کار می‌کند
System.out.println(nullStr.length());   // خطا: NullPointerException (بیشتر در ماژول ۱۱)
```

### چطور امن هر دو حالت را بررسی کنیم؟

چون `str.isEmpty()` وقتی `str` برابر `null` باشد خطا می‌دهد، باید اول چک کنی `null` نیست:

```java
if (str == null || str.isEmpty()) {
    System.out.println("رشته خالی است یا اصلاً وجود ندارد");
}
```

⚠️ **ترتیب اینجا حیاتی است!** به‌خاطر رفتار **Short-Circuit** عملگر `||` (یادت هست ماژول ۰۲؟)، اگر
`str == null` باشد، جاوا اصلاً سراغ `str.isEmpty()` نمی‌رود (چون نتیجه‌ی `||` از قبل معلوم شده: `true`).
اما اگر ترتیب را برعکس بنویسی، وقتی `str` واقعاً `null` باشد، خطا می‌گیری:

```java
// درست: null == اول چک می‌شود، اگر true بود، isEmpty() اصلاً اجرا نمی‌شود
if (str == null || str.isEmpty()) { ... }

// اشتباه: اگر str واقعاً null باشد، همین‌جا NullPointerException می‌گیری!
if (str.isEmpty() || str == null) { ... }
```

### یک ترفند امن دیگر برای مقایسه با `.equals()`

اگر می‌خواهی یک متغیر را با یک رشته‌ی ثابت (literal) مقایسه کنی، **رشته‌ی ثابت را اول بنویس**، نه متغیر
را — این‌طوری حتی اگر متغیر `null` باشد، به‌جای خطا، فقط `false` می‌گیری:

```java
String status = null;

// اشتباه: اگر status برابر null باشد، NullPointerException می‌گیری
if (status.equals("active")) { ... }

// درست: اگر status برابر null باشد، فقط false برمی‌گردد، خطا نمی‌گیری
if ("active".equals(status)) { ... }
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
