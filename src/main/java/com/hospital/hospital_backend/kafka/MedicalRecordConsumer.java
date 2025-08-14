package com.hospital.hospital_backend.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hospital.hospital_backend.models.MedicalRecord;
import com.hospital.hospital_backend.services.EmailService;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class MedicalRecordConsumer {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final EmailService emailService;

    public MedicalRecordConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(topics = "${kafka.topic.records}", groupId = "hospital-group")
    public void handleMedicalRecordEvent(String message) {
        try {
            MedicalRecord event = objectMapper.readValue(message, MedicalRecord.class);
            String email = event.getPatientEmail();

            String subject = "New Medical Record Created";
            String body = String.format(
                    "Dear Patient,\n\nA new medical record has been added for you:\n\nDiagnosis: %s\nTreatment: %s\nDate: %s\n\nRegards,\nHospital Team",
                    event.getDiagnosis(), event.getTreatment(), event.getRecordDate());

            emailService.sendEmail(email, subject, body);
            System.out.println("Medical record notification sent to: " + email);
        } catch (Exception e) {
            System.err.println("Failed to process medical record event: " + e.getMessage());
        }
    }
}
