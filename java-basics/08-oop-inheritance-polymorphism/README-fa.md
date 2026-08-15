# ۰۸ - وراثت و پلی‌مورفیسم (Inheritance & Polymorphism)

## وراثت (Inheritance) چیست؟

وراثت به یک کلاس اجازه می‌دهد فیلدها و متدهای کلاس دیگری را "به ارث ببرد" و روی آن‌ها بنا شود.
این برای جلوگیری از تکرار کد بین کلاس‌های مشابه استفاده می‌شود.

```java
class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println(name + " is eating");
    }

    public String makeSound() {
        return "...";
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name); // صدا زدن سازنده‌ی کلاس والد (Animal)
    }

    @Override
    public String makeSound() {
        return "Woof!";
    }
}
```

- `extends` → یعنی `Dog` یک `Animal` هست (به‌علاوه‌ی ویژگی‌های خاص خودش).
- `super(...)` → داخل سازنده‌ی کلاس فرزند، سازنده‌ی کلاس والد را صدا می‌زند.
- `@Override` → به کامپایلر و به خواننده‌ی کد می‌گوید که این متد، نسخه‌ی این کلاس از متدی است که در والد
  تعریف شده (و کمک می‌کند اگر امضای متد را اشتباه بنویسی، کامپایلر خطا بدهد).

### `protected` — یک سطح دسترسی جدید

- `private` → فقط همین کلاس.
- `protected` → همین کلاس + کلاس‌های فرزند (حتی اگر در پکیج دیگری باشند).
- `public` → همه جا.

## پلی‌مورفیسم (Polymorphism)

پلی‌مورفیسم یعنی می‌توانی با یک **نوع مرجع مشترک** (مثلاً `Animal`)، رفتارهای **متفاوت** را صدا بزنی،
بسته به این‌که شیء واقعی از چه زیرکلاسی ساخته شده:

```java
Animal[] animals = { new Dog("Rex"), new Cat("Whiskers") };

for (Animal animal : animals) {
    animal.eat();                          // متد مشترک از Animal
    System.out.println(animal.makeSound()); // ولی هرکدام رفتار خاص خودش را دارد!
}
// خروجی:
// Rex is eating
// Woof!
// Whiskers is eating
// Meow!
```

JVM در زمان اجرا (Runtime) تشخیص می‌دهد که هر عضو آرایه واقعاً از چه کلاسی است و متد **override شده‌ی
همان کلاس** را اجرا می‌کند. این را **Dynamic Dispatch** یا **Runtime Polymorphism** می‌نامند.

## چرا این برای تو مهم است؟

فریم‌ورک‌هایی مثل **Spring** به‌شدت روی پلی‌مورفیسم بنا شده‌اند. مثلاً وقتی یک `interface` (ماژول ۰۹) تزریق
می‌شود، Spring در زمان اجرا تصمیم می‌گیرد کدام implementation واقعی صدا زده شود — دقیقاً همین مفهوم.

## `Object` — والد همه‌ی کلاس‌ها

هر کلاسی که در جاوا می‌نویسی، به‌صورت پیش‌فرض (حتی اگر ننویسی) از کلاس `Object` ارث‌بری می‌کند.
متدهایی مثل `toString()`, `equals()`, `hashCode()` از همین کلاس `Object` می‌آیند و می‌توانی
آن‌ها را override کنی (همان‌طور که در ماژول ۰۷ با `toString()` دیدیم).

## اجرا و تمرین

```bash
javac *.java && java Example
```
