package com.example.demo.service;

import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.entity.UserStatus;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    private UserRepository userRepository;
    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        userService = new UserServiceImpl(userRepository);
    }

    @Test
    void create_success() {
        User u = new User();
        u.setEmail("a@mail.com");

        when(userRepository.existsByEmail("a@mail.com")).thenReturn(false);
        when(userRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        User saved = userService.create(u);

        assertEquals("a@mail.com", saved.getEmail());
        verify(userRepository).save(u);
    }

    @Test
    void create_emailExists_shouldThrow() {
        User u = new User();
        u.setEmail("a@mail.com");
        when(userRepository.existsByEmail("a@mail.com")).thenReturn(true);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> userService.create(u));
        assertEquals("Email already exists", ex.getMessage());
        verify(userRepository, never()).save(any());
    }

    @Test
    void getByEmail_notFound_shouldThrow() {
        when(userRepository.findByEmail("x@mail.com")).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> userService.getByEmail("x@mail.com"));
        assertEquals("User not found", ex.getMessage());
    }

    @Test
    void changeStatus_success() {
        User u = new User();
        u.setId(1L);
        u.setStatus(UserStatus.ACTIVE);

        when(userRepository.findById(1L)).thenReturn(Optional.of(u));
        when(userRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        userService.changeStatus(1L, "BLOCKED");

        assertEquals(UserStatus.BLOCKED, u.getStatus());
        verify(userRepository).save(u);
    }

    @Test
    void changeRole_success() {
        User u = new User();
        u.setId(1L);
        u.setRole(Role.USER);

        when(userRepository.findById(1L)).thenReturn(Optional.of(u));
        when(userRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        userService.changeRole(1L, "ADMIN");

        assertEquals(Role.ADMIN, u.getRole());
        verify(userRepository).save(u);
    }
}
