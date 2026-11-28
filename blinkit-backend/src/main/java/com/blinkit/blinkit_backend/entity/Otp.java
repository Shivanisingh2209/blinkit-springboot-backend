package com.blinkit.blinkit_backend.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "otps")
public class Otp {

    @Id
    private String id;

    private String phoneNumber;

    private String otp;

    private String purpose; // REGISTER or LOGIN

    private LocalDateTime expiryTime;

    private int attempts = 0;

    private LocalDateTime createdAt = LocalDateTime.now();
}
