package com.example.demo.service;

import com.example.demo.entity.Brand;
import com.example.demo.repository.BrandRepository;
import com.example.demo.service.impl.BrandServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BrandServiceImplTest {

    private BrandRepository brandRepository;
    private BrandServiceImpl brandService;

    @BeforeEach
    void setUp() {
        brandRepository = mock(BrandRepository.class);
        brandService = new BrandServiceImpl(brandRepository);
    }

    @Test
    void create_success_trimName() {
        Brand b = new Brand();
        b.setName("  Nike  ");

        when(brandRepository.existsByName("Nike")).thenReturn(false);
        when(brandRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Brand saved = brandService.create(b);

        assertEquals("Nike", saved.getName());
        verify(brandRepository).save(any());
    }

    @Test
    void create_brandExists_shouldThrow() {
        Brand b = new Brand();
        b.setName(" Nike ");

        when(brandRepository.existsByName("Nike")).thenReturn(true);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> brandService.create(b));
        assertEquals("Brand already exists", ex.getMessage());
        verify(brandRepository, never()).save(any());
    }

    @Test
    void getById_success() {
        Brand b = new Brand();
        b.setId(1L);

        when(brandRepository.findById(1L)).thenReturn(Optional.of(b));

        Brand found = brandService.getById(1L);

        assertEquals(1L, found.getId());
    }

    @Test
    void getById_notFound_shouldThrow() {
        when(brandRepository.findById(9L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> brandService.getById(9L));
        assertEquals("Brand not found", ex.getMessage());
    }

    @Test
    void delete_callsDeleteWithEntity() {
        Brand b = new Brand();
        b.setId(2L);

        when(brandRepository.findById(2L)).thenReturn(Optional.of(b));

        brandService.delete(2L);

        verify(brandRepository).delete(b);
    }
}
