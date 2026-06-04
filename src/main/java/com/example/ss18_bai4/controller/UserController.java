package com.example.ss18_bai4.controller;

import com.example.ss18_bai4.service.UserService;
import lombok.RequiredArgsConstructor;
import com.example.ss18_bai4.entity.User;
import com.example.ss18_bai4.dto.RoleRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PutMapping("/{id}/role")
    public User updateRole(@PathVariable Long id, @RequestBody RoleRequest request) {
        return userService.updateRole(id, request.getRole());
    }

    @GetMapping("/me")
    public User getMe(Authentication authentication) {

        return userService.getCurrentUser(authentication.getName());
    }
}