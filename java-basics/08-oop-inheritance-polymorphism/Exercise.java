class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    public double calculateArea() {
        // TODO 1: این متد پایه فعلاً 0.0 برمی‌گرداند؛ هر زیرکلاس آن را override می‌کند.
        return 0.0;
    }

    public void describe() {
        // TODO 2: با استفاده از this.name و this.calculateArea()، یک پیام چاپ کن، مثل:
        // "Circle has area: 78.5"
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Circle"); // سازنده‌ی والد (Shape) صدا زده می‌شود
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        // TODO 3: مساحت دایره را برگردان: Math.PI * radius * radius
        return 0.0;
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        super("Rectangle");
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        // TODO 4: مساحت مستطیل را برگردان: width * height
        return 0.0;
    }
}

public class Exercise {
    public static void main(String[] args) {
        Circle circle = new Circle(5);
        circle.describe();

        Rectangle rectangle = new Rectangle(4, 6);
        rectangle.describe();

        // TODO 5 (چالش پلی‌مورفیسم): یک آرایه‌ی Shape[] بساز که شامل circle و rectangle باشد،
        // با یک حلقه‌ی for-each روی آن پیمایش کن و describe() هرکدام را صدا بزن.
    }
}
