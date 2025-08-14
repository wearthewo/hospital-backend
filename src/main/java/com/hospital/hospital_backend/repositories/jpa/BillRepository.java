package com.hospital.hospital_backend.repositories.jpa;

import com.hospital.hospital_backend.models.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill, Long> {
}
