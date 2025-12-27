package com.example.demo.service;

import com.example.demo.entity.Sneaker;

import java.util.List;

public interface SneakerService {
    Sneaker create(Sneaker sneaker);
    Sneaker getById(Long id);
    List<Sneaker> findAll();
    Sneaker update(Long id, Sneaker sneaker);
    void delete(Long id);
}
