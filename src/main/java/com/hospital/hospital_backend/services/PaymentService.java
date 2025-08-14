package com.hospital.hospital_backend.services;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    @Value("${stripe.secret.key}")
    private String stripeSecretKey;

    @Value("${stripe.currency}")
    private String currency;

    public PaymentIntent createPaymentIntent(Long amountInEuros, String description) throws StripeException {
        Stripe.apiKey = stripeSecretKey;
        PaymentIntentCreateParams params =
                PaymentIntentCreateParams.builder()
                        .setAmount(amountInEuros * 100)  // Convert euros to cents
                        .setCurrency(currency)
                        .setDescription(description)
                        .build();

        return PaymentIntent.create(params);
    }

}
