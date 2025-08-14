package com.hospital.hospital_backend.kafka;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hospital.hospital_backend.services.EmailService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    private final EmailService emailService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public NotificationConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(topics = "${kafka.topic.appointments}", groupId = "hospital-group")
    public void handleAppointmentNotification(String message) {
        try {
            JsonNode json = objectMapper.readTree(message);
            String email = json.get("patientEmail").asText();
            String patient = json.get("patientName").asText();
            String doctor = json.get("doctorName").asText();
            String time = json.get("appointmentTime").asText();

            String subject = "Your Appointment Confirmation";
            String body = String.format("Dear %s,\n\nYour appointment with Dr. %s is scheduled for %s.\n\nThank you,\nHospital Team",
                    patient, doctor, time);

            emailService.sendEmail(email, subject, body);
            System.out.println("Sent confirmation email to: " + email);
        } catch (Exception e) {
            System.err.println("Failed to process appointment event: " + e.getMessage());
        }
    }
}
