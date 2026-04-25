package com.smartfood.order.service;

import com.smartfood.order.client.ProductClient;
import com.smartfood.order.dto.OrderRequestDto;
import com.smartfood.order.dto.OrderResponseDto;
import com.smartfood.order.dto.ProductDto;
import com.smartfood.order.model.Order;
import com.smartfood.order.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    public OrderService(OrderRepository orderRepository, ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.productClient = productClient;
    }

    public OrderResponseDto createOrder(OrderRequestDto request) {
        log.info("Creating order: productId={}, quantity={}",
                request.getProductId(), request.getQuantity());

        ProductDto product = productClient.getProductById(request.getProductId());
        double totalPrice = product.getPrice() * request.getQuantity();

        Order order = new Order(
                null,
                product.getId(),
                product.getName(),
                request.getQuantity(),
                totalPrice
        );
        Order saved = orderRepository.save(order);

        log.info("Order created: orderId={}, totalPrice={}", saved.getOrderId(), saved.getTotalPrice());
        return OrderResponseDto.fromEntity(saved);
    }

    public List<OrderResponseDto> getAllOrders() {
        log.info("Fetching all orders");
        return orderRepository.findAll().stream()
                .map(OrderResponseDto::fromEntity)
                .toList();
    }
}
