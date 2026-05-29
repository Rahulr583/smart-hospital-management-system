package com.hospital.controller;

import com.hospital.entity.User;
import com.hospital.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {

        User existingUser = userRepository.findByEmail(user.getEmail());

        if(existingUser != null){
            return ResponseEntity.badRequest()
                    .body("Email Already Exists");
        }

        userRepository.save(user);

        return ResponseEntity.ok("User Registered Successfully");
    }

   @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        Optional<User> user = userRepository.findByEmail(request.getEmail());

        if (user.isEmpty()) {
            return ResponseEntity
            .badRequest()
            .body(Map.of("message", "User Not Found"));
        }

        User u = user.get();

        if (!u.getPassword().equals(request.getPassword())) {
            return ResponseEntity
            .badRequest()
            .body(Map.of("message", "Wrong Password"));
        }

        return ResponseEntity.ok(
                Map.of(
                        "message", "Login Success",
                        "email", u.getEmail(),
                        "name", u.getName()
                    )
        );
    }
}