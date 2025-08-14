package com.hospital.hospital_backend.services;

import com.hospital.hospital_backend.models.Bill;
import com.hospital.hospital_backend.repositories.jpa.BillRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {

    private final BillRepository billRepository;

    public BillService(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Optional<Bill> getBill(Long id) {
        return billRepository.findById(id);
    }

    public Bill createBill(Bill bill) {
        return billRepository.save(bill);
    }

    public Bill updateBill(Long id, Bill updatedBill) {
        return billRepository.findById(id)
                .map(b -> {
                    b.setAmount(updatedBill.getAmount());
                    b.setPaid(updatedBill.getPaid());
                    b.setPatient(updatedBill.getPatient());
                    return billRepository.save(b);
                }).orElseThrow(() -> new RuntimeException("Bill not found"));
    }

    public void deleteBill(Long id) {
        billRepository.deleteById(id);
    }
}
