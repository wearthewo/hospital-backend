package com.hospital.hospital_backend.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Value("${kafka.topic.appointments}")
    private String appointmentsTopic;

    @Value("${kafka.topic.records}")
    private String recordsTopic;



    @Bean
    public NewTopic appointmentsTopic() {
        return TopicBuilder.name(appointmentsTopic)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic recordsTopic() {
        return TopicBuilder.name(recordsTopic)
                .partitions(3)
                .replicas(1)
                .build();
    }


    
}
