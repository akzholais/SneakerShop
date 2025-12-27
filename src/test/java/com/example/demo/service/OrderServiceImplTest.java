package com.example.demo.service;

import com.example.demo.dto.request.OrderCreateRequest;
import com.example.demo.dto.request.OrderItemRequest;
import com.example.demo.dto.request.OrderStatusUpdateRequest;
import com.example.demo.dto.response.OrderResponse;
import com.example.demo.entity.*;
import com.example.demo.mapper.OrderMapper;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.SneakerRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceImplTest {

    private OrderRepository orderRepository;
    private UserRepository userRepository;
    private SneakerRepository sneakerRepository;
    private OrderMapper orderMapper;
    private OrderServiceImpl orderService;

    @BeforeEach
    void setUp() {
        orderRepository = mock(OrderRepository.class);
        userRepository = mock(UserRepository.class);
        sneakerRepository = mock(SneakerRepository.class);
        orderMapper = mock(OrderMapper.class);

        orderService = new OrderServiceImpl(orderRepository, userRepository, sneakerRepository, orderMapper);
    }

    @Test
    void create_success_totalCalculatedAndSaved() {
        User user = new User();
        user.setId(10L);

        Sneaker sneaker = new Sneaker();
        sneaker.setId(1L);
        sneaker.setPrice(new BigDecimal("100.00"));

        OrderCreateRequest req = new OrderCreateRequest();
        req.setUserId(10L);

        OrderItemRequest itemReq = new OrderItemRequest();
        itemReq.setSneakerId(1L);
        itemReq.setQuantity(2);

        req.setItems(List.of(itemReq));

        when(userRepository.findById(10L)).thenReturn(Optional.of(user));
        when(sneakerRepository.findById(1L)).thenReturn(Optional.of(sneaker));

        when(orderRepository.save(any(Order.class))).thenAnswer(inv -> {
            Order o = inv.getArgument(0);
            o.setId(5L);
            return o;
        });

        Order savedFull = new Order();
        savedFull.setId(5L);
        savedFull.setUser(user);
        savedFull.setStatus(OrderStatus.NEW);
        savedFull.setTotalAmount(new BigDecimal("200.00"));

        when(orderRepository.findWithItemsById(5L)).thenReturn(Optional.of(savedFull));

        OrderResponse resp = OrderResponse.builder()
                .id(5L)
                .userId(10L)
                .status(OrderStatus.NEW)
                .totalAmount(new BigDecimal("200.00"))
                .items(List.of())
                .build();

        when(orderMapper.toResponse(savedFull)).thenReturn(resp);

        OrderResponse result = orderService.create(req);

        assertNotNull(result);
        assertEquals(5L, result.getId());
        assertEquals(10L, result.getUserId());
        assertEquals(new BigDecimal("200.00"), result.getTotalAmount());
        assertEquals(OrderStatus.NEW, result.getStatus());

        verify(orderRepository).save(any(Order.class));
        verify(orderRepository).findWithItemsById(5L);
        verify(orderMapper).toResponse(savedFull);
    }

    @Test
    void create_userNotFound_shouldThrow() {
        OrderCreateRequest req = new OrderCreateRequest();
        req.setUserId(999L);
        req.setItems(List.of());

        when(userRepository.findById(999L)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> orderService.create(req));
        assertTrue(ex.getMessage().contains("User not found"));
        verify(orderRepository, never()).save(any());
    }

    @Test
    void create_sneakerNotFound_shouldThrow() {
        User user = new User();
        user.setId(10L);

        OrderCreateRequest req = new OrderCreateRequest();
        req.setUserId(10L);

        OrderItemRequest itemReq = new OrderItemRequest();
        itemReq.setSneakerId(777L);
        itemReq.setQuantity(1);
        req.setItems(List.of(itemReq));

        when(userRepository.findById(10L)).thenReturn(Optional.of(user));
        when(sneakerRepository.findById(777L)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> orderService.create(req));
        assertTrue(ex.getMessage().contains("Sneaker not found"));
        verify(orderRepository, never()).save(any());
    }

    @Test
    void create_sneakerPriceNull_shouldThrow() {
        User user = new User();
        user.setId(10L);

        Sneaker sneaker = new Sneaker();
        sneaker.setId(1L);
        sneaker.setPrice(null);

        OrderCreateRequest req = new OrderCreateRequest();
        req.setUserId(10L);

        OrderItemRequest itemReq = new OrderItemRequest();
        itemReq.setSneakerId(1L);
        itemReq.setQuantity(1);
        req.setItems(List.of(itemReq));

        when(userRepository.findById(10L)).thenReturn(Optional.of(user));
        when(sneakerRepository.findById(1L)).thenReturn(Optional.of(sneaker));

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> orderService.create(req));
        assertTrue(ex.getMessage().contains("Sneaker price is null"));
        verify(orderRepository, never()).save(any());
    }

    @Test
    void getById_success() {
        Order o = new Order();
        o.setId(1L);

        when(orderRepository.findWithItemsById(1L)).thenReturn(Optional.of(o));

        OrderResponse resp = OrderResponse.builder().id(1L).build();
        when(orderMapper.toResponse(o)).thenReturn(resp);

        OrderResponse result = orderService.getById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void updateStatus_success() {
        Order o = new Order();
        o.setId(1L);
        o.setStatus(OrderStatus.NEW);

        when(orderRepository.findById(1L)).thenReturn(Optional.of(o));
        when(orderRepository.findWithItemsById(1L)).thenReturn(Optional.of(o));

        OrderStatusUpdateRequest req = new OrderStatusUpdateRequest();
        req.setStatus(OrderStatus.PAID);

        OrderResponse resp = OrderResponse.builder().id(1L).status(OrderStatus.PAID).build();
        when(orderMapper.toResponse(o)).thenReturn(resp);

        OrderResponse result = orderService.updateStatus(1L, req);

        assertEquals(OrderStatus.PAID, result.getStatus());
        assertEquals(OrderStatus.PAID, o.getStatus());
    }
}
