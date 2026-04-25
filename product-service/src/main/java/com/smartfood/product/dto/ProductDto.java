package com.smartfood.product.dto;

import com.smartfood.product.model.Product;

public class ProductDto {

    private String id;
    private String name;
    private double price;

    public ProductDto() {
    }

    public ProductDto(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public static ProductDto fromEntity(Product product) {
        return new ProductDto(product.getId(), product.getName(), product.getPrice());
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
