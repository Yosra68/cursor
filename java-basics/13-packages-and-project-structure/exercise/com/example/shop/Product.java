package com.example.shop;

public class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getPriceWithTax(double taxRate) {
        // TODO 1: قیمت با مالیات را برگردان: price + (price * taxRate / 100)
        return 0.0;
    }
}
