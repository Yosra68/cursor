interface PaymentProcessor {
    boolean processPayment(double amount);

    String getProviderName();
}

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

abstract class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    public abstract double calculateArea();

    public void describe() {
        System.out.println(name + " has area: " + calculateArea());
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

public class Example {

    // این متد نمی‌داند و اهمیتی نمی‌دهد که پرداخت با کدام روش انجام می‌شود؛
    // فقط با "قرارداد" PaymentProcessor کار می‌کند. این پایه‌ی Dependency Injection است.
    public static void checkout(PaymentProcessor processor, double amount) {
        System.out.println("Checking out with provider: " + processor.getProviderName());
        processor.processPayment(amount);
    }

    public static void main(String[] args) {
        checkout(new CreditCardProcessor(), 100.0);
        checkout(new PayPalProcessor(), 50.0);

        System.out.println("--- Abstract class ---");
        Shape circle = new Circle(4);
        circle.describe();

        // این خط کامپایل نمی‌شود؛ نمی‌توان از کلاس abstract مستقیم شیء ساخت:
        // Shape shape = new Shape("Generic");
    }
}
