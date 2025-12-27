package com.example.demo.mapper;

import com.example.demo.dto.request.SneakerCreateRequest;
import com.example.demo.dto.response.SneakerResponse;
import com.example.demo.entity.Sneaker;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SneakerMapper {

    default SneakerResponse toResponse(Sneaker sneaker) {
        if (sneaker == null) return null;

        return new SneakerResponse(
                sneaker.getId(),
                sneaker.getName(),
                sneaker.getPrice(),
                sneaker.getStock(),
                sneaker.getDescription(),
                sneaker.getCreatedAt(),
                sneaker.getBrand() != null ? sneaker.getBrand().getId() : null,
                sneaker.getBrand() != null ? sneaker.getBrand().getName() : null
        );
    }

    default Sneaker toEntity(SneakerCreateRequest request) {
        if (request == null) return null;

        Sneaker s = new Sneaker();
        s.setName(request.name());
        s.setPrice(request.price());
        s.setStock(request.stock());
        s.setDescription(request.description());
        return s;
    }
}
