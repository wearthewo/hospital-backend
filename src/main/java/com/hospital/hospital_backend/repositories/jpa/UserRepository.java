package com.hospital.hospital_backend.repositories.jpa;

import com.hospital.hospital_backend.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
