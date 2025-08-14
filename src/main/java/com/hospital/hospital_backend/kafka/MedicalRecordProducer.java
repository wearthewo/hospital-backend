package com.hospital.hospital_backend.kafka;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
public class MedicalRecordProducer {

    @Value("${kafka.topic.records}")
    private String recordsTopic;

    private final KafkaTemplate<String, String> kafkaTemplate;

    public MedicalRecordProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendReportTask(String message) {
        kafkaTemplate.send(recordsTopic, message);
    }
}

