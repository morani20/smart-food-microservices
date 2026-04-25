package com.smartfood.order.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class OrderRequestDto {

    @NotBlank(message = "productId must not be null or empty")
    private String productId;

    @Min(value = 1, message = "quantity must be greater than 0")
    private int quantity;

    public OrderRequestDto() {
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
