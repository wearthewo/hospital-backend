package com.hospital.hospital_backend.services;

import com.hospital.hospital_backend.models.Patient;
import com.hospital.hospital_backend.models.Role;
import com.hospital.hospital_backend.repositories.jpa.PatientRepository;
import com.hospital.hospital_backend.repositories.jpa.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public PatientService(PatientRepository patientRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }

    // New method: Create patient with linked user
    public Patient createPatientWithUser(Patient patient) {
        patient.getUser().setRole(Role.PATIENT);
        patient.getUser().setPassword(passwordEncoder.encode(patient.getUser().getPassword()));
        userRepository.save(patient.getUser());
        return patientRepository.save(patient);
    }

    public Patient updatePatient(Long id, Patient updatedPatient) {
        return patientRepository.findById(id)
                .map(existing -> {
                    existing.setUser(updatedPatient.getUser());
                    return patientRepository.save(existing);
                }).orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
}
