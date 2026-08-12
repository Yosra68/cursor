# ۱۲ - جاوای مدرن: Lambda و Stream API

اگر کدهای پروژه‌ی محل کارت را باز کنی، احتمالاً سینتکس‌هایی شبیه به `list.stream().filter(...)` یا
`() -> { ... }` می‌بینی. این‌ها ویژگی‌های جاوای مدرن (از جاوا ۸ به بعد) هستند و در کدهای Spring هم فراوان
استفاده می‌شوند.

## Interface تابعی (Functional Interface) — پیش‌نیاز Lambda

یک اینترفیس که **فقط یک متد abstract** دارد را Functional Interface می‌گویند:

```java
interface Calculator {
    int calculate(int a, int b);
}
```

## Lambda Expression چیست؟

Lambda یک راه **کوتاه** برای نوشتن implementation یک Functional Interface است، بدون نیاز به ساختن یک کلاس
جدید:

```java
// روش قدیمی (بدون lambda): باید یک کلاس کامل بسازی
Calculator oldWay = new Calculator() {
    @Override
    public int calculate(int a, int b) {
        return a + b;
    }
};

// روش جدید (با lambda): همان کار، در یک خط
Calculator sum = (a, b) -> a + b;

System.out.println(sum.calculate(3, 5)); // 8
```

### فرمت کلی Lambda

```
(پارامترها) -> بدنه
```

- اگر بدنه فقط یک عبارت است، نیازی به `{}` و `return` نیست: `(a, b) -> a + b`
- اگر چند خط کد داری، از `{}` و `return` استفاده کن: `(a, b) -> { int sum = a + b; return sum; }`

## `Stream API` — پردازش کالکشن‌ها به‌سبک تابعی

Stream به تو اجازه می‌دهد عملیات‌هایی مثل فیلتر کردن، تبدیل کردن، و جمع‌بندی داده‌ها را **زنجیره‌ای (chained)**
و خواناتر از حلقه‌ی `for` معمولی بنویسی.

```java
import java.util.List;
import java.util.stream.Collectors;

List<Integer> scores = List.of(85, 42, 90, 55, 78, 30);

// روش قدیمی با for
List<Integer> passingOldWay = new ArrayList<>();
for (int score : scores) {
    if (score >= 60) {
        passingOldWay.add(score);
    }
}

// روش جدید با Stream: همان کار
List<Integer> passing = scores.stream()
        .filter(score -> score >= 60)   // فقط نمره‌های >= 60 را نگه دار
        .collect(Collectors.toList());  // نتیجه را به List تبدیل کن

System.out.println(passing); // [85, 90, 78]
```

### چند عملیات پرکاربرد Stream

```java
scores.stream().filter(s -> s >= 60).count();               // تعداد نمرات قبولی
scores.stream().map(s -> s * 2).collect(Collectors.toList()); // هر عضو را تبدیل کن (map)
scores.stream().anyMatch(s -> s < 40);                       // آیا حداقل یکی شرط را دارد؟
scores.stream().allMatch(s -> s >= 0);                       // آیا همه شرط را دارند؟
scores.stream().max(Integer::compare);                        // بیشترین مقدار (Optional<Integer>)
```

### `forEach` — یک جایگزین کوتاه برای حلقه‌ی for-each

```java
scores.forEach(score -> System.out.println("Score: " + score));
```

## چرا این برای تو مهم است؟

در پروژه‌های واقعی Spring/Cucumber، اغلب می‌بینی که به‌جای فیلتر کردن یک لیست با حلقه، از
`.stream().filter(...)` استفاده شده. فهمیدن این سینتکس به تو کمک می‌کند کدهای موجود در پروژه‌ی محل کار
را راحت‌تر بخوانی، حتی اگر خودت هنوز آن‌ها را ننویسی.

## اجرا و تمرین

```bash
javac Example.java && java Example
```
