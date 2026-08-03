package com.practice.orderservice.service;

import com.practice.orderservice.client.ProductClient;
import com.practice.orderservice.dto.OrderItemRequest;
import com.practice.orderservice.dto.OrderRequest;
import com.practice.orderservice.dto.OrderResponse;
import com.practice.orderservice.dto.ProductResponse;
import com.practice.orderservice.entity.OrderItem;
import com.practice.orderservice.entity.Orders;
import com.practice.orderservice.exception.InvalidOrderException;
import com.practice.orderservice.exception.ResourceNotFoundException;
import com.practice.orderservice.mapper.OrderMapper;
import com.practice.orderservice.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductClient productClient;

    @Override
    @Retry(name = "productService")
    @CircuitBreaker(name="productService", fallbackMethod = "createOrderFallback")
    public OrderResponse createOrder(OrderRequest orderRequest) {

        if (orderRequest.getItems() == null || orderRequest.getItems().isEmpty()) {
            throw new InvalidOrderException("Order must contain at least one item.");
        }

        Orders orders = new Orders();
        double total = 0;

        List<OrderItem> orderItemsList =  new ArrayList<>();

        for(OrderItemRequest itemRequest : orderRequest.getItems())
        {
            ProductResponse  product = productClient.getProductById(itemRequest.getProductId());

            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(product.getId());
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setPrice(product.getPrice());

            orderItem.setOrders(orders);

            total=total+itemRequest.getQuantity()*product.getPrice();

            orderItemsList.add(orderItem);

        }

        orders.setItems(orderItemsList);
        orders.setTotalAmount(total);
        orders.setOrderDate(java.time.LocalDateTime.now());
        Orders savedOrder = orderRepository.save(orders);

        OrderResponse orderResponse = OrderMapper.toOrderResponse(savedOrder);

        return orderResponse;
    }

    @Override
    public OrderResponse getOrder(Long orderId) {
        Orders orders = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));

        OrderResponse orderResponse = OrderMapper.toOrderResponse(orders);

        return orderResponse;
    }

    public OrderResponse createOrderFallback(OrderRequest orderRequest, Exception ex) {
        throw new RuntimeException("Oops! Product Service is temporarily unavailable. Please try again later."+ex.getMessage());
    }
}
