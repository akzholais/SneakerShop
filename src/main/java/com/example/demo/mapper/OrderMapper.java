package com.example.demo.mapper;

import com.example.demo.dto.response.OrderItemResponse;
import com.example.demo.dto.response.OrderResponse;
import com.example.demo.entity.Order;
import com.example.demo.entity.OrderItem;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "items", source = "items")
    OrderResponse toResponse(Order order);

    @Mapping(target = "sneakerId", source = "sneaker.id")
    OrderItemResponse toItemResponse(OrderItem item);

    List<OrderResponse> toResponseList(List<Order> orders);

    @AfterMapping
    default void fillNullItems(@MappingTarget OrderResponse.OrderResponseBuilder b, Order order) {
    }
}
