package com.practice.orderservice.service;

import com.practice.orderservice.client.ProductClient;
import com.practice.orderservice.dto.OrderItemRequest;
import com.practice.orderservice.dto.ProductResponse;
import com.practice.orderservice.entity.OrderItem;
import com.practice.orderservice.entity.Orders;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductServiceClient {

    @Autowired
    private ProductClient productClient;


    @Retry(name = "productService")
    @CircuitBreaker(name="productService", fallbackMethod = "createOrderFallback")
    public ProductResponse getProduct(OrderItemRequest orderItemRequest) {
        return productClient.getProductById(orderItemRequest.getProductId());
    }

    @Retry(name = "productService")
    @CircuitBreaker(name="productService", fallbackMethod = "reduceStockFallback")
    public void reduceStock(Orders savedOrder) {
        for (OrderItem orderItem : savedOrder.getItems()) {
            productClient.reduceStock(orderItem.getQuantity(), orderItem.getProductId());
        }

    }

    public ProductResponse createOrderFallback(OrderItemRequest orderItemRequest, Exception ex) {
        throw new RuntimeException("Oops! Product Service is temporarily unavailable. Please try again later."+ex.getMessage());
    }

    public void reduceStockFallback(Orders savedOrder, Exception ex) {
        throw new RuntimeException("Oops! Product Service is temporarily unavailable. Please try again later."+ex.getMessage());
    }


}
