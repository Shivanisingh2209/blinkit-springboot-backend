
package com.blinkit.blinkit_backend.service;

import com.blinkit.blinkit_backend.entity.Otp;
import com.blinkit.blinkit_backend.repository.OtpRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class OtpService {

    private final OtpRepository otpRepository;

    private final SecureRandom secureRandom = new SecureRandom();

    public OtpService(OtpRepository otpRepository) {
        this.otpRepository = otpRepository;
    }

    // Generate and save a 6-digit OTP
    public void generateOtp(String phoneNumber, String purpose) {

        String otpCode = String.format(
                "%06d",
                secureRandom.nextInt(1000000)
        );

        // Remove previous OTP for this phone number and purpose
        otpRepository.deleteByPhoneNumberAndPurpose(
                phoneNumber,
                purpose
        );

        Otp otp = new Otp();

        otp.setPhoneNumber(phoneNumber);
        otp.setOtp(otpCode);
        otp.setPurpose(purpose);
        otp.setExpiryTime(LocalDateTime.now().plusMinutes(5));
        otp.setAttempts(0);
        otp.setCreatedAt(LocalDateTime.now());

        otpRepository.save(otp);

        // Development only: print OTP in IntelliJ console
        System.out.println("================================");
        System.out.println("BLINKIT OTP");
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Purpose: " + purpose);
        System.out.println("OTP: " + otpCode);
        System.out.println("================================");
    }

    // Verify OTP
    public void verifyOtp(
            String phoneNumber,
            String otpCode,
            String purpose
    ) {

        Otp otp = otpRepository
                .findTopByPhoneNumberAndPurposeOrderByCreatedAtDesc(
                        phoneNumber,
                        purpose
                )
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "OTP not found. Please request a new OTP."
                ));

        // Check expiry
        if (LocalDateTime.now().isAfter(otp.getExpiryTime())) {

            otpRepository.delete(otp);

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "OTP expired. Please request a new OTP."
            );
        }

        // Maximum 5 incorrect attempts
        if (otp.getAttempts() >= 5) {

            otpRepository.delete(otp);

            throw new ResponseStatusException(
                    HttpStatus.TOO_MANY_REQUESTS,
                    "Maximum OTP attempts exceeded. Request a new OTP."
            );
        }

        // Check OTP
        if (!otp.getOtp().equals(otpCode)) {

            otp.setAttempts(otp.getAttempts() + 1);
            otpRepository.save(otp);

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid OTP. Please try again."
            );
        }

        // OTP successfully verified
        otpRepository.delete(otp);
    }
}
