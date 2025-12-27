package com.example.demo.service;

import com.example.demo.entity.Sneaker;
import com.example.demo.repository.SneakerRepository;
import com.example.demo.service.impl.SneakerServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SneakerServiceImplTest {

    private SneakerRepository sneakerRepository;
    private SneakerServiceImpl sneakerService;

    @BeforeEach
    void setUp() {
        sneakerRepository = mock(SneakerRepository.class);
        sneakerService = new SneakerServiceImpl(sneakerRepository);
    }

    @Test
    void create_success() {
        Sneaker s = new Sneaker();
        s.setName("Air");

        when(sneakerRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Sneaker saved = sneakerService.create(s);

        assertEquals("Air", saved.getName());
        verify(sneakerRepository).save(any());
    }

    @Test
    void getById_notFound_shouldThrow() {
        when(sneakerRepository.findById(7L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> sneakerService.getById(7L));
        assertEquals("Sneaker not found", ex.getMessage());
    }

    @Test
    void update_success() {
        Sneaker existing = new Sneaker();
        existing.setId(1L);
        existing.setName("Old");

        Sneaker input = new Sneaker();
        input.setName("New");
        input.setDescription("D");
        input.setStock(5);
        input.setPrice(null);

        when(sneakerRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(sneakerRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Sneaker updated = sneakerService.update(1L, input);

        assertEquals("New", updated.getName());
        assertEquals("D", updated.getDescription());
        assertEquals(5, updated.getStock());
        verify(sneakerRepository).save(existing);
    }

    @Test
    void delete_success() {
        Sneaker existing = new Sneaker();
        existing.setId(1L);

        when(sneakerRepository.findById(1L)).thenReturn(Optional.of(existing));

        sneakerService.delete(1L);

        verify(sneakerRepository).delete(existing);
    }
}
