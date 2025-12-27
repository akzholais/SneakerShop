package com.example.demo.service.impl;

import com.example.demo.entity.Sneaker;
import com.example.demo.repository.SneakerRepository;
import com.example.demo.service.SneakerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SneakerServiceImpl implements SneakerService {

    private final SneakerRepository sneakerRepository;

    public SneakerServiceImpl(SneakerRepository sneakerRepository) {
        this.sneakerRepository = sneakerRepository;
    }

    @Override
    public Sneaker create(Sneaker sneaker) {
        return sneakerRepository.save(sneaker);
    }

    @Override
    public Sneaker getById(Long id) {
        return sneakerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sneaker not found"));
    }

    @Override
    public List<Sneaker> findAll() {
        return sneakerRepository.findAll();
    }

    @Override
    public Sneaker update(Long id, Sneaker sneaker) {
        Sneaker existing = getById(id);
        existing.setName(sneaker.getName());
        existing.setPrice(sneaker.getPrice());
        existing.setStock(sneaker.getStock());
        existing.setDescription(sneaker.getDescription());
        return sneakerRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        sneakerRepository.delete(getById(id));
    }
}
