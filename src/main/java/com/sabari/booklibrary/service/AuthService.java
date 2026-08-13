package com.sabari.booklibrary.service;

import com.sabari.booklibrary.dto.*;
import com.sabari.booklibrary.model.User;
import com.sabari.booklibrary.repository
        .UserRepository;
import com.sabari.booklibrary.security.JwtUtil;
import org.springframework.beans.factory.annotation
        .Autowired;
import org.springframework.security.crypto.password
        .PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public String register(
            RegisterRequest request) {
        if (userRepo.existsByEmail(
                request.getEmail())) {
            return "Email already exists!";
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(
                request.getPassword()));
        user.setRole(User.Role.USER);
        userRepo.save(user);
        return "Registration successful!";
    }

    public AuthResponse login(
            LoginRequest request) {
        User user = userRepo
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found!"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {
            throw new RuntimeException(
                    "Invalid password!");
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().toString());

        return new AuthResponse(
                token,
                user.getRole().toString(),
                user.getUsername(),
                user.getUserId()
        );
    }
}
