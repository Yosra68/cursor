public class Solution {
    public static void main(String[] args) {
        String productName = "Laptop";
        double productPrice = 1250.50;
        int quantity = 3;
        final double DISCOUNT_RATE = 0.1;
        boolean isInStock = true;

        System.out.println("Product: " + productName);
        System.out.println("Price: " + productPrice);
        System.out.println("Quantity: " + quantity);
        System.out.println("Discount rate: " + DISCOUNT_RATE);
        System.out.println("In stock? " + isInStock);

        double totalPrice = quantity * productPrice;
        System.out.println("Total price: " + totalPrice);
    }
}
