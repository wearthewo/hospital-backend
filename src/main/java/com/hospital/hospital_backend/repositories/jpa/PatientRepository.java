package com.hospital.hospital_backend.repositories.jpa;

import com.hospital.hospital_backend.models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
