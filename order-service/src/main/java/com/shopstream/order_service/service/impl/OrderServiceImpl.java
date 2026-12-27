package com.shopstream.order_service.service.impl;

import com.shopstream.order_service.dto.request.CreateOrderRequest;
import com.shopstream.order_service.dto.response.OrderResponse;
import com.shopstream.order_service.entity.Order;
import com.shopstream.order_service.enums.OrderStatus;
import com.shopstream.order_service.repository.OrderRepository;
import com.shopstream.order_service.service.OrderService;
import org.springframework.stereotype.Service;
import java.util.UUID;
import com.shopstream.order_service.exception.OrderNotFoundException;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {

        Order order = new Order();

        order.setCustomerId(request.getCustomerId());
        order.setTotalAmount(request.getTotalAmount());
        order.setStatus(OrderStatus.PENDING);

        Order savedOrder = orderRepository.save(order);

        OrderResponse response = new OrderResponse();

        response.setId(savedOrder.getId());
        response.setCustomerId(savedOrder.getCustomerId());
        response.setTotalAmount(savedOrder.getTotalAmount());
        response.setStatus(savedOrder.getStatus());
        response.setCreatedAt(savedOrder.getCreatedAt());

        return response;
    }

    @Override
    public OrderResponse getOrderById(UUID orderId) {
        Order order=orderRepository.findById(orderId)
                .orElseThrow(()-> new OrderNotFoundException("Order not found with Id"+ orderId));

        OrderResponse response=new OrderResponse();
        response.setId(orderId);
        response.setCustomerId(order.getCustomerId());
        response.setTotalAmount(order.getTotalAmount());
        response.setStatus(order.getStatus());
        response.setCreatedAt(order.getCreatedAt());

        return response;
    }
}