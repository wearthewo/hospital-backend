package com.hospital.hospital_backend.models;

import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@Document(collection = "medical_records")
public class MedicalRecord {

    @Id
    private String id;

    private Long patientId; // MySQL patient ID
    private String patientEmail;
    private String diagnosis;
    private String treatment;
    private LocalDate recordDate; // Changed to LocalDate for proper handling
}
