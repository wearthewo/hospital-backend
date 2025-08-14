package com.hospital.hospital_backend.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hospital.hospital_backend.models.MedicalRecord;
import com.hospital.hospital_backend.models.Patient;
import com.hospital.hospital_backend.repositories.jpa.PatientRepository;
import com.hospital.hospital_backend.repositories.mongo.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientRepository patientRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @Value("${kafka.topic.records}")
    private String medicalRecordTopic;

    public MedicalRecordService(MedicalRecordRepository medicalRecordRepository,
                                PatientRepository patientRepository,
                                KafkaTemplate<String, String> kafkaTemplate) {
        this.medicalRecordRepository = medicalRecordRepository;
        this.patientRepository = patientRepository;
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = new ObjectMapper();
    }

    public List<MedicalRecord> getAllRecords() {
        return medicalRecordRepository.findAll();
    }

    public Optional<MedicalRecord> getMedicalRecord(String id) {
        return medicalRecordRepository.findById(id);
    }

    public List<MedicalRecord> getRecordsByPatientId(Long patientId) {
        return medicalRecordRepository.findByPatientId(patientId);
    }

    public MedicalRecord createRecord(MedicalRecord record) {
        // Ensure patient exists
        Patient patient = patientRepository.findById(record.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        // Set email automatically from patient entity
        record.setPatientEmail(patient.getUser().getEmail());

        // Save in MongoDB
        MedicalRecord saved = medicalRecordRepository.save(record);

        // Send to Kafka
        try {
            String json = objectMapper.writeValueAsString(saved);
            kafkaTemplate.send(medicalRecordTopic, json);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to send record event", e);
        }

        return saved;
    }

    public MedicalRecord updateMedicalRecord(String id, MedicalRecord updatedRecord) {
        return medicalRecordRepository.findById(id)
                .map(existing -> {
                    existing.setDiagnosis(updatedRecord.getDiagnosis());
                    existing.setTreatment(updatedRecord.getTreatment());
                    existing.setRecordDate(updatedRecord.getRecordDate());
                    return medicalRecordRepository.save(existing);
                }).orElseThrow(() -> new RuntimeException("Medical record not found"));
    }

    public void deleteMedicalRecord(String id) {
        medicalRecordRepository.deleteById(id);
    }
}
