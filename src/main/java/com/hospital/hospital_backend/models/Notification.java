package com.hospital.hospital_backend.models;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "notifications")
public class Notification {

    @Id
    private String id;

    private String type; // EMAIL, SMS, KAFKA_EVENT
    private String message;
    private LocalDateTime createdAt;
}
