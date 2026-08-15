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

## `return` داخل `if` — خروج زودهنگام از متد

یکی از رایج‌ترین و مفیدترین الگوها در جاوا این است که `return` را داخل یک `if` بگذاری تا اگر شرطی
برقرار بود، **فوراً از کل متد خارج شوی** — دقیقاً مثل ماژول ۰۴ که `break`/`continue` را داخل `if`
می‌گذاشتیم، اما با یک تفاوت مهم:

| کلیدواژه | چه چیزی را متوقف می‌کند؟ |
|----------|------------------------------|
| `break` | فقط همان **حلقه** (یا `switch`) را |
| `continue` | فقط همین **تکرار** حلقه را (حلقه ادامه پیدا می‌کند) |
| `return` | **کل متد** را — هرجا که باشی، حتی وسط چند حلقه‌ی تودرتو، یک‌باره خارج می‌شوی |

### مثال ۱: چند `if` پشت‌سرهم، بدون نیاز به `else`

```java
public static String getGrade(int score) {
    if (score >= 90) {
        return "A"; // اگر این اجرا شود، بقیه‌ی متد اصلاً اجرا نمی‌شود
    }
    if (score >= 70) {
        return "B";
    }
    return "C";
}
```

نکته‌ی جالب: اینجا نیازی به `else` نیست! چون `return` خودش تضمین می‌کند که اگر خط بالا اجرا شد، به خط
پایین اصلاً نمی‌رسیم — پس نوشتن `else if` زائد است (هرچند اشتباه هم نیست، فقط رایج‌تر است بدون `else`
بنویسی وقتی از `return` استفاده می‌کنی).

### مثال ۲: Guard Clause (خروج زودهنگام برای ورودی نامعتبر)

یک الگوی خیلی رایج در کد واقعی: اول شرط‌های نامعتبر/استثنایی را با `return` رد کن، بعد برو سراغ منطق اصلی:

```java
public static double calculateDiscount(double price, boolean isMember) {
    if (price <= 0) {
        return 0; // guard clause: ورودی نامعتبر را همین اول رد می‌کنیم
    }
    if (isMember) {
        return price * 0.9;
    }
    return price;
}
```

این الگو باعث می‌شود کد **تودرتو (nested)** نشود — به‌جای این‌که کل منطق اصلی داخل یک `if` بزرگ
بسته‌بندی شود، شرط‌های استثنایی زود رد می‌شوند و بقیه‌ی کد "صاف" و راحت‌تر خوانده می‌شود.

### مثال ۳: `return` بدون مقدار در متد `void`

در متد `void` هم می‌توانی `return;` (بدون هیچ مقداری) بنویسی — فقط یعنی "همین‌جا از متد خارج شو":

```java
public static void processOrder(int quantity) {
    if (quantity <= 0) {
        System.out.println("Invalid quantity");
        return; // فقط از متد خارج می‌شود، مقداری برنمی‌گرداند چون void است
    }
    System.out.println("Processing " + quantity + " items");
}
```

### ⚠️ نکته‌ی مهم: کامپایلر مجبورت می‌کند همه‌ی مسیرها یک مقدار برگردانند

اگر متدت `void` نباشد، **هر مسیر ممکنی** که برنامه می‌تواند طی کند باید در نهایت به یک `return` برسد؛
وگرنه خطای کامپایل می‌گیری:

```java
public static String getGradeBad(int score) {
    if (score >= 90) {
        return "A";
    }
    // اینجا نه return هست و نه else -> کامپایلر نمی‌داند اگر score < 90 بود چه چیزی برگردد
} // خطا: missing return statement
```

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
