package com.example;

import com.example.shop.Cart;
import com.example.shop.Product;

public class Main {
    public static void main(String[] args) {
        Cart cart = new Cart();
        Product laptop = new Product("Laptop", 1200.0);
        Product mouse = new Product("Mouse", 25.0);

        cart.addProduct(laptop);
        cart.addProduct(mouse);

        System.out.println("Total price: " + cart.getTotalPrice());
        System.out.println("Product count: " + cart.getProductCount());

        System.out.println("Laptop price with 9% tax: " + laptop.getPriceWithTax(9));
    }
}
