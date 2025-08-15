package com.gigfinder.controller;

import com.gigfinder.dto.RegisterDTO;
import com.gigfinder.dto.LoginDTO;
import com.gigfinder.model.User;
import com.gigfinder.model.enums.Role;
import com.gigfinder.repository.UserRepository;
import com.gigfinder.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public User register(@RequestBody RegisterDTO dto) {
        User user = User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .passwordHash(dto.getPassword()) // Hash in production!
                .role(Role.valueOf(dto.getRole()))
                .build();
        return userRepository.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginDTO dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
        // Add password check in production
        return jwtUtil.generateToken(user.getEmail(), user.getRole().name());
    }
}
