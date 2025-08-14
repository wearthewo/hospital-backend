package com.hospital.hospital_backend.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="doctors")
public class Doctor {

    @Id
    private Long id; // Same as User ID

    @OneToOne
    @MapsId
    @JoinColumn(name = "id") // Explicitly join on ID
    private User user;

    private String specialization;
    private String phone;
}


