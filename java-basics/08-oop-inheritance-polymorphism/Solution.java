class ShapeSolution {
    protected String name;

    public ShapeSolution(String name) {
        this.name = name;
    }

    public double calculateArea() {
        return 0.0;
    }

    public void describe() {
        System.out.println(this.name + " has area: " + this.calculateArea());
    }
}

class CircleSolution extends ShapeSolution {
    private double radius;

    public CircleSolution(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class RectangleSolution extends ShapeSolution {
    private double width;
    private double height;

    public RectangleSolution(double width, double height) {
        super("Rectangle");
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }
}

public class Solution {
    public static void main(String[] args) {
        CircleSolution circle = new CircleSolution(5);
        circle.describe();

        RectangleSolution rectangle = new RectangleSolution(4, 6);
        rectangle.describe();

        System.out.println("--- Polymorphism ---");
        ShapeSolution[] shapes = { circle, rectangle };
        for (ShapeSolution shape : shapes) {
            shape.describe();
        }
    }
}
