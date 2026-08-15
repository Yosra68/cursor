# 🌱 راهنمای مفهومی Spring و Dependency Injection

## Spring چیست؟

Spring یک فریم‌ورک جاوا برای ساختن اپلیکیشن‌هاست که یک کار اصلی و چند کار جانبی انجام می‌دهد. کار اصلی‌اش:
**مدیریت ساختن و به‌هم‌وصل‌کردن اشیاء برنامه‌ی تو**، به‌جای این‌که خودت با `new` همه‌چیز را دستی بسازی.

## مشکلی که Spring حل می‌کند

بدون Spring، اگر کلاس A به کلاس B نیاز داشته باشد، باید خودت آن را دستی بسازی:

```java
public class OrderService {
    private PaymentService paymentService;

    public OrderService() {
        this.paymentService = new PaymentService(new PaymentGateway(new HttpClient()));
        // هرچه زنجیره‌ی وابستگی‌ها بیشتر شود، این کار پیچیده‌تر و کثیف‌تر می‌شود
    }
}
```

این مشکلات دارد:
1. `OrderService` باید بداند `PaymentService` چطور ساخته می‌شود (و آن هم باید بداند `PaymentGateway`
   چطور ساخته می‌شود، و همین‌طور تا آخر).
2. برای تست کردن `OrderService` به‌تنهایی (بدون ساختن یک `PaymentService` واقعی)، سخت می‌شود.

## راه‌حل: Dependency Injection (تزریق وابستگی)

به‌جای این‌که یک کلاس **خودش** وابستگی‌هایش را بسازد، این وابستگی‌ها از بیرون به آن **تزریق (inject)**
می‌شوند — معمولاً از طریق پارامترهای سازنده (constructor):

```java
public class OrderService {
    private final PaymentService paymentService;

    // به‌جای ساختن PaymentService، آن را می‌گیریم
    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
}
```

حالا `OrderService` نمی‌داند و اهمیتی نمی‌دهد `PaymentService` چطور ساخته می‌شود. یک نفر دیگر (یک
"container") مسئول ساختن و وصل کردن همه‌ی این‌ها به هم است — و آن "یک نفر دیگر" همان **Spring** است.

## Spring Bean و ApplicationContext

- **Spring Bean**: هر شیءای که Spring مدیریت (ساخت و نگه‌داری) می‌کند.
- **ApplicationContext**: "ظرف" یا container ای که همه‌ی Bean ها در آن نگه‌داری می‌شوند.

با annotation هایی مثل `@Service`, `@Component`, `@Repository`, به Spring می‌گویی "این کلاس را
خودت بساز و مدیریت کن":

```java
@Service
public class AccountService {
    // Spring یک (و فقط یک، به‌طور پیش‌فرض) نمونه از این کلاس می‌سازد
    // و هرجا که به AccountService نیاز باشد، همین نمونه را تزریق می‌کند.
}
```

## چطور Spring می‌فهمد چه چیزی را کجا تزریق کند؟

Spring در زمان راه‌اندازی (startup)، تمام کلاس‌های علامت‌گذاری‌شده (`@Service`, `@Component`, ...) را
اسکن می‌کند، و وقتی می‌بیند کلاس دیگری در **سازنده‌اش** به یکی از این‌ها نیاز دارد، همان نمونه‌ی
ساخته‌شده را پاس می‌دهد:

```java
public class AccountSteps {
    private final AccountService accountService;

    // Spring می‌بیند این متد یک AccountService لازم دارد،
    // و همان Bean ای که با @Service ساخته را اینجا تزریق می‌کند
    public AccountSteps(AccountService accountService) {
        this.accountService = accountService;
    }
}
```

این را **Constructor Injection** می‌گویند و روش پیشنهادی و رایج‌ترین نوع تزریق در Spring مدرن است
(روش‌های دیگر مثل `@Autowired` روی یک فیلد هم وجود دارند، اما constructor injection خواناتر و
تست‌پذیرتر است).

## ارتباط با ماژول ۰۹ (اینترفیس‌ها)

اگر به‌جای یک کلاس مشخص، یک **interface** تزریق شود:

```java
public interface NotificationSender {
    void send(String message);
}

@Service
public class EmailNotificationSender implements NotificationSender {
    public void send(String message) { ... }
}

public class OrderService {
    public OrderService(NotificationSender sender) { // به interface وابسته است، نه implementation خاص
        this.sender = sender;
    }
}
```

Spring در زمان اجرا تصمیم می‌گیرد کدام implementation واقعی (`EmailNotificationSender` یا هر چیز
دیگری که همان interface را implement کرده) را تزریق کند. `OrderService` هیچ‌وقت لازم نیست بداند
implementation دقیق چیست — این دقیقاً همان مفهومی است که در ماژول ۰۹ با مثال `PaymentProcessor` دیدی.

## ارتباط با Cucumber

پکیج `cucumber-spring` این امکان را می‌دهد که step definition ها (مثل `AccountSteps`) هم مثل بقیه‌ی
کلاس‌های برنامه، وابستگی‌هایشان را از طریق Spring تزریق‌شده بگیرند، به‌جای این‌که خودشان دستی
سرویس‌ها را با `new` بسازند. این یعنی تست‌ها دقیقاً از همان Bean هایی استفاده می‌کنند که در برنامه‌ی
واقعی هم استفاده می‌شوند — تست‌ها به رفتار واقعی برنامه نزدیک‌تر می‌مانند.

جزئیات و مثال کامل و قابل‌اجرا: پروژه‌ی [`bdd-capstone/`](../bdd-capstone/README-fa.md)
