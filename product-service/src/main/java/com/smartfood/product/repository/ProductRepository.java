package com.smartfood.product.repository;

import com.smartfood.product.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ProductRepository {

    private final Map<String, Product> products = new ConcurrentHashMap<>();

    public ProductRepository() {
        save(new Product("1", "Burger", 10.0));
        save(new Product("2", "Pizza", 25.0));
        save(new Product("3", "Pasta", 15.0));
        save(new Product("4", "Salad", 8.0));
        save(new Product("5", "Soda", 3.0));
    }

    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    public Optional<Product> findById(String id) {
        return Optional.ofNullable(products.get(id));
    }

    public Product save(Product product) {
        products.put(product.getId(), product);
        return product;
    }
}
