package com.example.demo.mapper;

import com.example.demo.dto.request.BrandCreateRequest;
import com.example.demo.dto.response.BrandResponse;
import com.example.demo.entity.Brand;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BrandMapper {
    BrandResponse toResponse(Brand brand);

    @Mapping(target = "id", ignore = true)
    Brand toEntity(BrandCreateRequest request);
}
