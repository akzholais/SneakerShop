package com.example.demo.controller;

import com.example.demo.dto.request.UserUpdateRequest;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    public UserController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @GetMapping("/me")
    public UserResponse me(Authentication authentication) {
        User user = userService.getByEmail(authentication.getName());
        return userMapper.toResponse(user);
    }

    @PutMapping("/me")
    public UserResponse updateMe(Authentication authentication,
                                 @Valid @RequestBody UserUpdateRequest request) {

        User user = userService.getByEmail(authentication.getName());
        user.setFullName(request.fullName());

        User saved = userService.save(user);
        return userMapper.toResponse(saved);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<UserResponse> getAll() {
        return userService.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{id}/role")
    public void changeRole(@PathVariable Long id,
                           @RequestParam String role) {
        userService.changeRole(id, role);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{id}/status")
    public void changeStatus(@PathVariable Long id,
                             @RequestParam String status) {
        userService.changeStatus(id, status);
    }
}
