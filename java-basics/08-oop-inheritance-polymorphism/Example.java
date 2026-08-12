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
        super(name); // سازنده‌ی Animal را صدا می‌زند
    }

    @Override
    public String makeSound() {
        return "Woof!";
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Meow!";
    }

    // یک متد اضافه که فقط مخصوص Cat است (نه Animal)
    public void scratch() {
        System.out.println(name + " is scratching");
    }
}

public class Example {
    public static void main(String[] args) {
        Dog dog = new Dog("Rex");
        Cat cat = new Cat("Whiskers");

        dog.eat();
        System.out.println(dog.makeSound());

        cat.eat();
        System.out.println(cat.makeSound());
        cat.scratch();

        System.out.println("--- Polymorphism ---");
        // یک آرایه از نوع Animal که می‌تواند هر زیرکلاسی از Animal را نگه دارد
        Animal[] animals = { new Dog("Buddy"), new Cat("Milo") };

        for (Animal animal : animals) {
            animal.eat();                          // متد مشترک
            System.out.println(animal.makeSound()); // رفتار متفاوت بسته به نوع واقعی شیء
        }
    }
}
