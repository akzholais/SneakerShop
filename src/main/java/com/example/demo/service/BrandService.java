package com.example.demo.service;

import com.example.demo.entity.Brand;

import java.util.List;

public interface BrandService {
    Brand create(Brand brand);
    Brand getById(Long id);
    List<Brand> findAll();
    void delete(Long id);
}
