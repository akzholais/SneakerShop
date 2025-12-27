package com.example.demo.service;

import com.example.demo.dto.request.OrderCreateRequest;
import com.example.demo.dto.request.OrderStatusUpdateRequest;
import com.example.demo.dto.response.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse create(OrderCreateRequest request);
    OrderResponse getById(Long id);
    List<OrderResponse> getAll();
    OrderResponse updateStatus(Long id, OrderStatusUpdateRequest request);
}
