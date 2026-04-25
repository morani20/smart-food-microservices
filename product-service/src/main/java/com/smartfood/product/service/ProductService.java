package com.smartfood.product.service;

import com.smartfood.product.dto.ProductDto;
import com.smartfood.product.exception.ProductNotFoundException;
import com.smartfood.product.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<ProductDto> getAllProducts() {
        log.info("Fetching all products");
        return repository.findAll().stream()
                .map(ProductDto::fromEntity)
                .toList();
    }

    public ProductDto getProductById(String id) {
        log.info("Fetching product with id={}", id);
        return repository.findById(id)
                .map(ProductDto::fromEntity)
                .orElseThrow(() -> {
                    log.warn("Product not found: id={}", id);
                    return new ProductNotFoundException("Product not found: " + id);
                });
    }
}
