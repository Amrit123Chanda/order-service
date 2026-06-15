package com.practice.orderservice.service;

import com.practice.orderservice.client.ProductClient;
import com.practice.orderservice.dto.OrderItemRequest;
import com.practice.orderservice.dto.OrderRequest;
import com.practice.orderservice.dto.OrderResponse;
import com.practice.orderservice.dto.ProductResponse;
import com.practice.orderservice.entity.OrderItem;
import com.practice.orderservice.entity.Orders;
import com.practice.orderservice.repository.OrderRepository;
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
    public OrderResponse createOrder(OrderRequest orderRequest) {

        Orders orders = new Orders();
        double total = 0;

        List<OrderItem> orderItemsList =  new ArrayList<>();

        for(OrderItemRequest itemRequest : orderRequest.getItems())
        {
            ProductResponse product = productClient.getProductById(itemRequest.getProductId());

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
        Orders savedOrder = orderRepository.save(orders);

        OrderResponse orderResponse = new OrderResponse();
        orderResponse.setOrderId(savedOrder.getId());
        orderResponse.setOrderDate(savedOrder.getOrderDate());
        orderResponse.setTotalAmount(savedOrder.getTotalAmount());

        List<OrderItemRequest> orderItemRequestList = new ArrayList<>();
        for(OrderItem orderItem : savedOrder.getItems())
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
