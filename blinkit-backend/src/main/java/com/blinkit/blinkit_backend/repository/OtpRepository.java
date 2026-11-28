package com.blinkit.blinkit_backend.repository;

import com.blinkit.blinkit_backend.entity.Otp;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface OtpRepository extends MongoRepository<Otp, String> {

    Optional<Otp> findTopByPhoneNumberAndPurposeOrderByCreatedAtDesc(
            String phoneNumber,
            String purpose
    );

    void deleteByPhoneNumberAndPurpose(
            String phoneNumber,
            String purpose
    );
}
