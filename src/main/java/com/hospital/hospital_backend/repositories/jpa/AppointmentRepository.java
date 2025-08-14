package com.hospital.hospital_backend.repositories.jpa;

import com.hospital.hospital_backend.models.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}