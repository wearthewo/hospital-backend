package com.hospital.hospital_backend.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hospital.hospital_backend.models.*;
import com.hospital.hospital_backend.repositories.jpa.AppointmentRepository;
import com.hospital.hospital_backend.repositories.jpa.PatientRepository;
import com.hospital.hospital_backend.repositories.jpa.DoctorRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${kafka.topic.appointments}")
    private String appointmentsTopic;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              PatientRepository patientRepository,
                              DoctorRepository doctorRepository,
                              KafkaTemplate<String, String> kafkaTemplate) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Optional<Appointment> getAppointment(Long id) {
        return appointmentRepository.findById(id);
    }

    public Appointment createAppointment(Appointment appointment) {
        if (appointment.getPatient() == null || appointment.getDoctor() == null) {
            throw new IllegalArgumentException("Patient and Doctor are required");
        }

        // Fetch full patient and doctor from DB to ensure User is loaded
        Patient patient = patientRepository.findById(appointment.getPatient().getId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        Doctor doctor = doctorRepository.findById(appointment.getDoctor().getId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        if (appointment.getStatus() == null) {
            appointment.setStatus(AppointmentStatus.PENDING); // enforce default
        }

        Appointment saved = appointmentRepository.save(appointment);

        // Build Kafka event
        Map<String, String> event = new HashMap<>();
        event.put("appointmentId", String.valueOf(saved.getId()));
        event.put("patientName", patient.getUser().getUsername());
        event.put("patientEmail", patient.getUser().getEmail());
        event.put("doctorName", doctor.getUser().getUsername());
        event.put("doctorEmail", doctor.getUser().getEmail());
        event.put("appointmentTime", saved.getAppointmentTime().toString());
        event.put("status", saved.getStatus().name());

        try {
            kafkaTemplate.send(appointmentsTopic, objectMapper.writeValueAsString(event));
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize appointment event", e);
        }

        return saved;
    }

    public Appointment updateAppointment(Long id, Appointment updated) {
        return appointmentRepository.findById(id)
                .map(existing -> {
                    if (updated.getAppointmentTime() != null) {
                        existing.setAppointmentTime(updated.getAppointmentTime());
                    }
                    if (updated.getStatus() != null) {
                        existing.setStatus(updated.getStatus());
                    }
                    if (updated.getPatient() != null) {
                        Patient patient = patientRepository.findById(updated.getPatient().getId())
                                .orElseThrow(() -> new RuntimeException("Patient not found"));
                        existing.setPatient(patient);
                    }
                    if (updated.getDoctor() != null) {
                        Doctor doctor = doctorRepository.findById(updated.getDoctor().getId())
                                .orElseThrow(() -> new RuntimeException("Doctor not found"));
                        existing.setDoctor(doctor);
                    }
                    return appointmentRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }
}
