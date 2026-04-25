package com.smartfood.order.client;

import com.smartfood.order.dto.ProductDto;
import com.smartfood.order.exception.ProductNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductClient {

    private static final Logger log = LoggerFactory.getLogger(ProductClient.class);

    private final RestTemplate restTemplate;
    private final String productServiceUrl;

    public ProductClient(RestTemplate restTemplate,
                         @Value("${product.service.url}") String productServiceUrl) {
        this.restTemplate = restTemplate;
        this.productServiceUrl = productServiceUrl;
    }

    public ProductDto getProductById(String productId) {
        String url = productServiceUrl + "/products/" + productId;
        log.info("Calling Product Service: GET {}", url);
        try {
            return restTemplate.getForObject(url, ProductDto.class);
        } catch (HttpClientErrorException.NotFound notFound) {
            log.warn("Product Service returned 404 for productId={}", productId);
            throw new ProductNotFoundException("Product not found: " + productId);
        }
    }
}
