package com.hospital.hospital_backend.controllers;

import com.hospital.hospital_backend.services.PaymentService;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Map<String, String>> createPayment(@RequestBody Map<String, Object> payload) {
        try {
            Long amount = Long.valueOf(payload.get("amount").toString()); // amount in cents
            String description = payload.getOrDefault("description", "Hospital Service").toString();

            PaymentIntent intent = paymentService.createPaymentIntent(amount, description);

            Map<String, String> response = new HashMap<>();
            response.put("clientSecret", intent.getClientSecret()); // send this to frontend
            return ResponseEntity.ok(response);

        } catch (StripeException e) {
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }
}
