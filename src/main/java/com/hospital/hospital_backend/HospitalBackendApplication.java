package com.hospital.hospital_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.hospital.hospital_backend.repositories.jpa")
@EnableMongoRepositories(basePackages = "com.hospital.hospital_backend.repositories.mongo")
public class HospitalBackendApplication {
	public static void main(String[] args) {
		SpringApplication.run(HospitalBackendApplication.class, args);
	}
}

