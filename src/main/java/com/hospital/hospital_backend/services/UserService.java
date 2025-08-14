package com.hospital.hospital_backend.services;

import com.hospital.hospital_backend.models.Role;
import com.hospital.hospital_backend.models.User;
import com.hospital.hospital_backend.repositories.jpa.UserRepository;
import com.hospital.hospital_backend.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    /**
     * Registers a new user with encoded password and default role as PATIENT.
     */
    public User registerUser(User user) {
        if (user.getRole() == null) {
            user.setRole(Role.PATIENT);
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    /**
     * Logs in a user and generates a JWT token.
     * @param username the username
     * @param rawPassword the raw password
     * @return JWT token if authentication is successful
     */
    public String login(String username, String rawPassword) {
        User user = userRepository.findByUsername(username);

        if (user != null && passwordEncoder.matches(rawPassword, user.getPassword())) {
            // Pass the actual role (e.g., "PATIENT") to JwtUtil
            return jwtUtil.generateToken(user);
        }
        throw new RuntimeException("Invalid username or password");
    }

    /**
     * Finds a user by username.
     */
    public Optional<User> findByUsername(String username) {
        return Optional.ofNullable(userRepository.findByUsername(username));
    }
}
