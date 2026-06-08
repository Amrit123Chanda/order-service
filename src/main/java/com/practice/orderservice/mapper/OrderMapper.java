package com.practice.orderservice.mapper;

import com.practice.orderservice.dto.OrderResponse;
import com.practice.orderservice.entity.Order;

public class OrderMapper {

    public OrderResponse toOrderResponse(Order order)
    {
        OrderResponse orderResponse = new OrderResponse();

        orderResponse.setOrderId(order.getId());
        orderResponse.setTotalAmount(order.getPrice());

        return orderResponse;
    }
}
