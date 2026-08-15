package com.example.shop;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public double getTotalPrice() {
        // TODO 2: با یک حلقه روی products، جمع کل product.getPrice() ها را برگردان.
        return 0.0;
    }

    public int getProductCount() {
        // TODO 3: تعداد محصولات داخل سبد را برگردان.
        return 0;
    }
}
