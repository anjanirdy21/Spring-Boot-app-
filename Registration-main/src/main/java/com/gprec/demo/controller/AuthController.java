package com.gprec.demo.controller;

import com.gprec.demo.model.User;
import com.gprec.demo.repository.UserRepository;
import com.gprec.demo.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // ✅ REGISTER USER
    @PostMapping("/register")
    public String register(@RequestBody User user) {

        // check if username already exists
        if (userRepository.existsByUsername(user.getUsername())) {
            return "Username already exists";
        }

        // save user
        userRepository.save(user);

        return "User registered successfully";
    }

    // ✅ LOGIN USER
    @PostMapping("/login")
    public String login(@RequestBody User request) {

        Optional<User> userOpt =
                userRepository.findByUsername(request.getUsername());

        if (userOpt.isEmpty()) {
            return "User not found";
        }

        User user = userOpt.get();

        if (!user.getPassword().equals(request.getPassword())) {
            return "Invalid password";
        }

        return JwtUtil.generateToken(user);
    }
}

