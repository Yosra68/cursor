# ۰۹ - اینترفیس و کلاس Abstract

این ماژول یکی از مهم‌ترین‌ها برای فهم Spring و Cucumber است، چون هر دو به‌شدت از `interface` استفاده می‌کنند.

## اینترفیس (Interface) چیست؟

اینترفیس یک **قرارداد (contract)** است: می‌گوید "هر کلاسی که این اینترفیس را پیاده‌سازی کند،
**باید** این متدها را داشته باشد"، اما خودش پیاده‌سازی (implementation) ندارد.

```java
interface PaymentProcessor {
    boolean processPayment(double amount);
    String getProviderName();
}
```

یک کلاس با `implements` می‌گوید "من این قرارداد را قبول می‌کنم و همه‌ی متدهایش را پیاده‌سازی می‌کنم":

```java
class CreditCardProcessor implements PaymentProcessor {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Processing $" + amount + " via credit card");
        return true;
    }

    @Override
    public String getProviderName() {
        return "CreditCard";
    }
}

class PayPalProcessor implements PaymentProcessor {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Processing $" + amount + " via PayPal");
        return true;
    }

    @Override
    public String getProviderName() {
        return "PayPal";
    }
}
```

## چرا اینترفیس مهم است؟ (این بخش را خوب بخوان!)

فرض کن یک متد داری که باید پرداخت را پردازش کند، اما **نمی‌خواهی** بداند از چه روش پرداختی استفاده می‌شود:

```java
public void checkout(PaymentProcessor processor, double amount) {
    processor.processPayment(amount);
}
```

این متد با **هر چیزی که PaymentProcessor را implement کرده باشد** کار می‌کند:

```java
checkout(new CreditCardProcessor(), 100.0);
checkout(new PayPalProcessor(), 50.0);
```

این را **"برنامه‌نویسی بر اساس اینترفیس، نه implementation"** می‌گویند و پایه‌ی
**Dependency Injection** در Spring است (بیشتر در [`docs/spring-and-di-fa.md`](../../docs/spring-and-di-fa.md)).
Spring دقیقاً همین کار را می‌کند: بر اساس تنظیمات، تصمیم می‌گیرد کدام implementation واقعی را به کلاس تو تزریق کند،
بدون این‌که کد تو نیاز داشته باشد بداند implementation دقیق چیست.

## کلاس Abstract

کلاس `abstract` چیزی بین کلاس معمولی و اینترفیس است:

- می‌تواند مثل اینترفیس متدهای **بدون پیاده‌سازی** داشته باشد (`abstract method`).
- اما می‌تواند مثل کلاس معمولی، متدهای **با پیاده‌سازی کامل** و فیلدها هم داشته باشد.
- **نمی‌توان مستقیماً از آن شیء ساخت** (`new Shape()` روی یک کلاس abstract خطا می‌دهد).

```java
abstract class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    // متد abstract: بدون بدنه، هر زیرکلاس باید آن را پیاده‌سازی کند
    public abstract double calculateArea();

    // متد معمولی: پیاده‌سازی کامل و مشترک برای همه‌ی زیرکلاس‌ها
    public void describe() {
        System.out.println(name + " has area: " + calculateArea());
    }
}
```

## اینترفیس در مقابل Abstract Class — کدام را استفاده کنم؟

| | Interface | Abstract Class |
|---|---|---|
| متد با پیاده‌سازی؟ | از جاوا ۸ به بعد، بله (`default` method) | بله |
| فیلد (state)؟ | خیر (فقط `static final` ثابت‌ها) | بله |
| یک کلاس چند تا می‌تواند داشته باشد؟ | یک کلاس می‌تواند چند اینترفیس را `implements` کند | یک کلاس فقط می‌تواند یک کلاس را `extends` کند |
| کِی استفاده کنم؟ | وقتی فقط می‌خوای یک "قرارداد رفتاری" تعریف کنی | وقتی چند کلاس مرتبط، کد/state مشترک هم دارند |

## اجرا و تمرین

```bash
javac *.java && java Example
```
