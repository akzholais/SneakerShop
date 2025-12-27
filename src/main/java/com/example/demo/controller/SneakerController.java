package com.example.demo.controller;

import com.example.demo.dto.request.SneakerCreateRequest;
import com.example.demo.dto.request.SneakerUpdateRequest;
import com.example.demo.dto.response.SneakerResponse;
import com.example.demo.entity.Sneaker;
import com.example.demo.mapper.SneakerMapper;
import com.example.demo.service.SneakerService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.Brand;
import com.example.demo.service.BrandService;


import java.util.List;

@RestController
@RequestMapping("/api/sneakers")
public class SneakerController {

    private final SneakerService sneakerService;
    private final SneakerMapper sneakerMapper;
    private final BrandService brandService;

    public SneakerController(SneakerService sneakerService,
                             SneakerMapper sneakerMapper,
                             BrandService brandService) {
        this.sneakerService = sneakerService;
        this.sneakerMapper = sneakerMapper;
        this.brandService = brandService;
    }


    @GetMapping
    public List<SneakerResponse> getAll() {
        return sneakerService.findAll()
                .stream()
                .map(sneakerMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public SneakerResponse getById(@PathVariable Long id) {
        return sneakerMapper.toResponse(sneakerService.getById(id));
    }

    @PreAuthorize("hasRole('MANAGER') or hasRole('ADMIN')")
    @PostMapping
    public SneakerResponse create(@Valid @RequestBody SneakerCreateRequest request) {
        Sneaker sneaker = sneakerMapper.toEntity(request);
        Brand brand = brandService.getById(request.brandId());
        sneaker.setBrand(brand);
        return sneakerMapper.toResponse(sneakerService.create(sneaker));
    }


    @PreAuthorize("hasRole('MANAGER') or hasRole('ADMIN')")
    @PutMapping("/{id}")
    public SneakerResponse update(@PathVariable Long id,
                                  @Valid @RequestBody SneakerUpdateRequest request) {

        Sneaker sneaker = new Sneaker();
        sneaker.setName(request.name());
        sneaker.setPrice(request.price());
        sneaker.setStock(request.stock());
        sneaker.setDescription(request.description());

        Brand brand = brandService.getById(request.brandId());
        sneaker.setBrand(brand);

        return sneakerMapper.toResponse(sneakerService.update(id, sneaker));
    }


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        sneakerService.delete(id);
    }
}
