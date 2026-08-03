package com.practice.orderservice.mapper;

import com.practice.orderservice.dto.OrderItemRequest;
import com.practice.orderservice.dto.OrderResponse;
import com.practice.orderservice.entity.OrderItem;
import com.practice.orderservice.entity.Orders;

import java.util.ArrayList;
import java.util.List;

public class OrderMapper {

    public static OrderResponse toOrderResponse(Orders order) {

        OrderResponse orderResponse = new OrderResponse();
        orderResponse.setOrderId(order.getId());
        orderResponse.setOrderDate(order.getOrderDate());
        orderResponse.setTotalAmount(order.getTotalAmount());

        List<OrderItemRequest> orderItemRequestList = new ArrayList<>();
        for(OrderItem orderItem : order.getItems())
        {
            OrderItemRequest orderItemRequest = new OrderItemRequest();
            orderItemRequest.setProductId(orderItem.getProductId());
            orderItemRequest.setQuantity(orderItem.getQuantity());

            orderItemRequestList.add(orderItemRequest);
        }

        orderResponse.setOrderItem(orderItemRequestList);

        return orderResponse;
    }
}
