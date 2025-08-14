package com.hospital.hospital_backend.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "patients")
public class Patient {

    @Id
    private Long id; // same as user ID

    @OneToOne
    @MapsId
    @JoinColumn(name = "id") // foreign key to User
    private User user;

    private String amka;
    private String phone;
    // Add patient-specific fields here
}
