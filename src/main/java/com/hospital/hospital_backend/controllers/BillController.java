package com.hospital.hospital_backend.controllers;

import com.hospital.hospital_backend.models.Bill;
import com.hospital.hospital_backend.services.BillService;
import com.hospital.hospital_backend.services.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    private final BillService billService;
    private final PatientService patientService;

    public BillController(BillService billService, PatientService patientService) {
        this.billService = billService;
        this.patientService = patientService;
    }

    @GetMapping
    public List<Bill> getAllBills() {
        return billService.getAllBills();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bill> getBill(@PathVariable Long id) {
        return billService.getBill(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Bill> createBill(@RequestBody Bill bill) {
        // Ensure patient exists
        if (bill.getPatient() == null || bill.getPatient().getId() == null ||
                patientService.getPatientById(bill.getPatient().getId()).isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        Bill savedBill = billService.createBill(bill);
        return ResponseEntity.ok(savedBill);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bill> updateBill(@PathVariable Long id, @RequestBody Bill bill) {
        try {
            Bill updated = billService.updateBill(id, bill);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBill(@PathVariable Long id) {
        billService.deleteBill(id);
        return ResponseEntity.noContent().build();
    }
}
