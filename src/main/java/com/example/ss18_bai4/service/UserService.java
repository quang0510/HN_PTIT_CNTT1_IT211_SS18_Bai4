package com.example.ss18_bai4.service;

import lombok.RequiredArgsConstructor;
import com.example.ss18_bai4.entity.User;
import com.example.ss18_bai4.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User updateRole(Long id, String role) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Khong thay nguoi dung"));

        user.setRole(role);

        return userRepository.save(user);
    }

    public User getCurrentUser(String username) {

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Khong thay nguoi dung"));
    }
}