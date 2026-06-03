package com.practice.orderservice.service;

import com.practice.orderservice.dto.OrderRequest;
import com.practice.orderservice.dto.OrderResponse;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService{


    @Override
    public OrderResponse createOrder(OrderRequest orderRequest) {
        return null;
    }
}
