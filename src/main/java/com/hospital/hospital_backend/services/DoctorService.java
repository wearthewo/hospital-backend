package com.hospital.hospital_backend.services;

import com.hospital.hospital_backend.models.Doctor;
import com.hospital.hospital_backend.models.Role;
import com.hospital.hospital_backend.repositories.jpa.DoctorRepository;
import com.hospital.hospital_backend.repositories.jpa.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DoctorService(DoctorRepository doctorRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Optional<Doctor> getDoctor(Long id) {
        return doctorRepository.findById(id);
    }

    // New method: Create doctor with linked user
    public Doctor createDoctorWithUser(Doctor doctor) {
        doctor.getUser().setRole(Role.DOCTOR);
        doctor.getUser().setPassword(passwordEncoder.encode(doctor.getUser().getPassword()));
        userRepository.save(doctor.getUser());
        return doctorRepository.save(doctor);
    }

    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
        return doctorRepository.findById(id)
                .map(existing -> {
                    existing.setUser(updatedDoctor.getUser());
                    existing.setSpecialization(updatedDoctor.getSpecialization());
                    return doctorRepository.save(existing);
                }).orElseThrow(() -> new RuntimeException("Doctor not found"));
    }

    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }
}
