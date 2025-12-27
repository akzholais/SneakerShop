package com.example.demo.service.impl;

import com.example.demo.dto.request.OrderCreateRequest;
import com.example.demo.dto.request.OrderItemRequest;
import com.example.demo.dto.request.OrderStatusUpdateRequest;
import com.example.demo.dto.response.OrderResponse;
import com.example.demo.entity.*;
import com.example.demo.mapper.OrderMapper;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.SneakerRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final SneakerRepository sneakerRepository;
    private final OrderMapper orderMapper;

    @Override
    public OrderResponse create(OrderCreateRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + request.getUserId()));

        Order order = Order.builder()
                .user(user)
                .status(OrderStatus.NEW)
                .totalAmount(BigDecimal.ZERO)
                .build();

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest it : request.getItems()) {
            Sneaker sneaker = sneakerRepository.findById(it.getSneakerId())
                    .orElseThrow(() -> new IllegalArgumentException("Sneaker not found: " + it.getSneakerId()));

            BigDecimal unitPrice = sneaker.getPrice();
            if (unitPrice == null) {
                throw new IllegalStateException("Sneaker price is null for sneakerId=" + sneaker.getId());
            }

            BigDecimal lineTotal = unitPrice.multiply(BigDecimal.valueOf(it.getQuantity()));

            OrderItem item = OrderItem.builder()
                    .sneaker(sneaker)
                    .quantity(it.getQuantity())
                    .unitPrice(unitPrice)
                    .lineTotal(lineTotal)
                    .build();

            order.addItem(item);
            total = total.add(lineTotal);
        }

        order.setTotalAmount(total);

        Order saved = orderRepository.save(order);

        return orderMapper.toResponse(
                orderRepository.findWithItemsById(saved.getId()).orElse(saved)
        );
    }

    @Override
    public OrderResponse getById(Long id) {
        Order order = orderRepository.findWithItemsById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
        return orderMapper.toResponse(order);
    }

    @Override
    public List<OrderResponse> getAll() {
        return orderMapper.toResponseList(orderRepository.findAll());
    }

    @Override
    public OrderResponse updateStatus(Long id, OrderStatusUpdateRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));

        order.setStatus(request.getStatus());

        return orderMapper.toResponse(
                orderRepository.findWithItemsById(order.getId()).orElse(order)
        );
    }
}
