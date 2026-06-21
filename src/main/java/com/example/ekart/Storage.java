package com.example.ekart;

import java.util.ArrayList;
import java.util.List;

public class Storage {
    public static List<Product> products = new ArrayList<>();
        static {
            products.add(new Product(1, "samsung", 15000));
            products.add(new Product(2, "iphone", 50000));
            products.add(new Product(3, "oneplus", 30000));
        }

}
