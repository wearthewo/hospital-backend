package com.hospital.hospital_backend.repositories.mongo;

import com.hospital.hospital_backend.models.Notification;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface NotificationRepository extends MongoRepository<Notification, String> {
}