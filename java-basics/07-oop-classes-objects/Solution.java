class ProductSolution {
    private String name;
    private double price;
    private int quantity;

    public ProductSolution(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double getTotalValue() {
        return price * quantity;
    }

    public void applyDiscount(double percent) {
        this.price = this.price - (this.price * percent / 100);
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "Product{name='" + name + "', price=" + price + ", quantity=" + quantity + "}";
    }
}

public class Solution {
    public static void main(String[] args) {
        ProductSolution laptop = new ProductSolution("Laptop", 1200.0, 2);
        System.out.println(laptop);
        System.out.println("Total value: " + laptop.getTotalValue());

        laptop.applyDiscount(10);
        System.out.println("Price after 10% discount: " + laptop.getPrice());
    }
}
