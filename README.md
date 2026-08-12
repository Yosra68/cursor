# 🎓 یادگیری جاوا از پایه (ویژه‌ی تست‌نویس‌هایی که با Cucumber/Gherkin/Spring کار می‌کنند)

سلام! این مخزن یک **دوره‌ی خودآموز جاوا** است که از صفر شروع می‌شود و قدم‌به‌قدم تا جایی پیش می‌رود که بتوانی کدهای پروژه‌ی
Cucumber + Gherkin + Spring محل کارت را واقعاً بفهمی و خودت هم step definition و کد جاوا بنویسی.

تمام توضیح‌ها **فارسی** هستند، اما طبق قرارداد رایج در دنیای برنامه‌نویسی، نام کلاس‌ها، متغیرها و کدها به **انگلیسی**
نوشته شده‌اند (دقیقاً مثل چیزی که در پروژه‌ی واقعی محل کارت می‌بینی).

## 🗺️ این مخزن چطور سازمان‌دهی شده؟

```
java-basics/            → ۱۴ ماژول آموزشی، از صفر تا جاوای مدرن (بدون نیاز به Maven)
  00-getting-started/
  01-variables-and-types/
  02-operators/
  03-control-flow/
  04-loops/
  05-arrays-and-strings/
  06-methods/
  07-oop-classes-objects/
  08-oop-inheritance-polymorphism/
  09-interfaces-abstract-classes/
  10-collections/
  11-exceptions/
  12-modern-java-lambda-streams/
  13-packages-and-project-structure/

bdd-capstone/            → پروژه‌ی نهایی: Maven + Spring + Cucumber/Gherkin
                            (همان چیزی که در محل کار با آن سر و کار داری)

docs/
  roadmap-fa.md          → نقشه‌ی راه کامل یادگیری + توضیح هر ماژول
  cucumber-gherkin-fa.md → راهنمای مفهومی Cucumber و Gherkin
  spring-and-di-fa.md    → راهنمای مفهومی Spring و Dependency Injection
```

## 🚀 از کجا شروع کنم؟

1. سند [`docs/roadmap-fa.md`](docs/roadmap-fa.md) را باز کن — نقشه‌ی راه کامل و ترتیب دقیق یادگیری در آن است.
2. وارد پوشه‌ی `java-basics/00-getting-started/` شو و فایل `README-fa.md` همان پوشه را بخوان.
3. هر ماژول یک الگوی ثابت دارد:
   - `README-fa.md` → توضیح مفهوم به فارسی همراه با مثال
   - `Example.java` → یک برنامه‌ی کامل و قابل‌اجرا برای دیدن مفهوم در عمل
   - `Exercise.java` → تمرینی با چند `// TODO` که باید خودت تکمیل کنی
   - `Solution.java` → پاسخ تمرین (فقط بعد از تلاش خودت نگاه کن!)
4. برای اجرای هر فایل جاوا (بدون نیاز به Maven یا IDE)، در همان پوشه این دستور را بزن:

```bash
javac Example.java && java Example
```

(برای `Exercise.java` هم دقیقاً همین‌طور: `javac Exercise.java && java Exercise`)

5. وقتی به ماژول `13-packages-and-project-structure` رسیدی، برای پروژه‌ی نهایی به پوشه‌ی
   `bdd-capstone/` برو و راهنمای همان پوشه را دنبال کن. آنجا یک پروژه‌ی واقعی Spring Boot + Cucumber
   با فایل‌های Gherkin (`.feature`) و step definitionهای جاوا می‌سازیم — دقیقاً همان چیزی که در کارت لازم داری.

## ✅ پیش‌نیازها

- **JDK نسخه‌ی ۱۷ یا بالاتر** (برای اجرای مثال‌ها). بررسی کن با: `java -version`
- برای پروژه‌ی نهایی (`bdd-capstone`): **Maven** (بررسی کن با: `mvn -version`)
- یک ویرایشگر کد — پیشنهاد: [IntelliJ IDEA Community Edition](https://www.jetbrains.com/idea/download/) (رایگان و بهترین گزینه برای جاوا)
  یا VS Code با extension پک "Extension Pack for Java"

## 💡 چند نکته‌ی مهم برای یادگیری بهتر

- **هر روز کم اما پیوسته تمرین کن.** ۳۰ دقیقه در روز بهتر از ۵ ساعت یک‌بار در هفته است.
- **قبل از دیدن `Solution.java`، حتماً خودت با `Exercise.java` تلاش کن.** یادگیری واقعی همان‌جا اتفاق می‌افتد.
- **پیام‌های خطا (Compile Error / Exception) را با دقت بخوان.** کامپایلر جاوا معمولاً می‌گوید دقیقاً مشکل کجاست.
- بعد از هر ماژول، سعی کن یک مثال کوچک از دنیای واقعی برای همان مفهوم خودت بسازی.
