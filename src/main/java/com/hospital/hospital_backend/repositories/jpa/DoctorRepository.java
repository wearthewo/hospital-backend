package com.hospital.hospital_backend.repositories.jpa;

import com.hospital.hospital_backend.models.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
