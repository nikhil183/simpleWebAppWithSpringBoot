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

    public void updateProduct(Product product) {
        int index = -1;
        for (int i = 0; i<products.size(); i++) {
            if (product.getProdId() == products.get(i).getProdId()) {
                index = i;
                break;
            }
        }
        products.set(index, product);
    }

    public void deleteProduct(int prodId) {
        int index = -1;
        for (int i = 0; i<products.size(); i++) {
            if (prodId == products.get(i).getProdId()) {
                index = i;
                break;
            }
        }
        products.remove(index);
    }
}
