package com.shopstream.order_service.service;

import com.shopstream.order_service.dto.request.CreateOrderRequest;
import com.shopstream.order_service.dto.response.OrderResponse;

import java.util.UUID;

public interface OrderService {

    OrderResponse createOrder(CreateOrderRequest request);

    OrderResponse getOrderById(UUID orderId);
}