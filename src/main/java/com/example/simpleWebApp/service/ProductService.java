package com.example.simpleWebApp.service;

import com.example.simpleWebApp.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    List<Product> products = new ArrayList<>(Arrays.asList(new Product(101, "iPhone", 50000),
            new Product(102, "Camera", 70000)));

    public List<Product> getProducts() {
        return products;
    }

    public Product getProductById(int prodId) {
        return products.stream().filter(product -> product.getProdId() == prodId).findFirst().orElse(new Product(100, "No Item", 0));
    }

    public void addProduct(Product product) {
        products.add(product);
    }
}
