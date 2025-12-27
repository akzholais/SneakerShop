package com.example.demo.service;

import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.entity.UserStatus;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.impl.UserDetailsServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserDetailsServiceImplTest {

    private UserRepository userRepository;
    private UserDetailsServiceImpl uds;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        uds = new UserDetailsServiceImpl(userRepository);
    }

    @Test
    void loadUserByUsername_success() {
        User u = new User();
        u.setEmail("a@mail.com");
        u.setPassword("x");
        u.setRole(Role.USER);
        u.setStatus(UserStatus.ACTIVE);

        when(userRepository.findByEmail("a@mail.com")).thenReturn(Optional.of(u));

        var details = uds.loadUserByUsername("a@mail.com");

        assertEquals("a@mail.com", details.getUsername());
        assertTrue(details.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_USER")));
    }

    @Test
    void loadUserByUsername_blocked_shouldThrow() {
        User u = new User();
        u.setEmail("a@mail.com");
        u.setStatus(UserStatus.BLOCKED);

        when(userRepository.findByEmail("a@mail.com")).thenReturn(Optional.of(u));

        assertThrows(DisabledException.class, () -> uds.loadUserByUsername("a@mail.com"));
    }

    @Test
    void loadUserByUsername_notFound_shouldThrow() {
        when(userRepository.findByEmail("x@mail.com")).thenReturn(Optional.empty());
        assertThrows(UsernameNotFoundException.class, () -> uds.loadUserByUsername("x@mail.com"));
    }
}
