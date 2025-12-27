package com.example.demo.controller;

import com.example.demo.dto.request.BrandCreateRequest;
import com.example.demo.dto.response.BrandResponse;
import com.example.demo.mapper.BrandMapper;
import com.example.demo.service.BrandService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
public class BrandController {

    private final BrandService brandService;
    private final BrandMapper brandMapper;

    public BrandController(BrandService brandService, BrandMapper brandMapper) {
        this.brandService = brandService;
        this.brandMapper = brandMapper;
    }

    @GetMapping
    public List<BrandResponse> getAll() {
        return brandService.findAll().stream().map(brandMapper::toResponse).toList();
    }

    @PreAuthorize("hasRole('MANAGER') or hasRole('ADMIN')")
    @PostMapping
    public BrandResponse create(@Valid @RequestBody BrandCreateRequest request) {
        return brandMapper.toResponse(brandService.create(brandMapper.toEntity(request)));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        brandService.delete(id);
    }
}
