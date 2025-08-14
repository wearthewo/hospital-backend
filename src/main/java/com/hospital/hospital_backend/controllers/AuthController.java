package com.hospital.hospital_backend.controllers;

import com.hospital.hospital_backend.models.User;
import com.hospital.hospital_backend.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        return ResponseEntity.ok(userService.registerUser(user));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> payload) {
        String token = userService.login(payload.get("username"), payload.get("password"));
        Map<String, String> body = new java.util.HashMap<>();
        body.put("token", token);
        return ResponseEntity.ok(body);
    }

//    @GetMapping("/register")
//    public ResponseEntity<String> getRegisterPage() {
//        return ResponseEntity.ok("Register page placeholder");
//    }
//
//    @GetMapping("/login")
//    public ResponseEntity<String> getLoginPage() {
//        return ResponseEntity.ok("Login page placeholder");
//    }

}
