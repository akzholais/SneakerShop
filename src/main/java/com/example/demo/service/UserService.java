package com.example.demo.service;

import com.example.demo.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> findAll();

    User create(User user);

    User save(User user);

    Optional<User> findByEmail(String email);

    User getByEmail(String email);

    User getById(Long id);

    void changeStatus(Long userId, String status);

    void changeRole(Long userId, String role);
}
