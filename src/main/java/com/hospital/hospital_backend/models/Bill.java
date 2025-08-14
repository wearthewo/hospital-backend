package com.hospital.hospital_backend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "bills")
@Data
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;
    private LocalDate billingDate;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    private Boolean paid;
}
