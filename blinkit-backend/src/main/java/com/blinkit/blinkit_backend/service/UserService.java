
package com.blinkit.blinkit_backend.service;

import com.blinkit.blinkit_backend.dto.RegisterRequest;
import com.blinkit.blinkit_backend.entity.User;
import com.blinkit.blinkit_backend.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final OtpService otpService;

    public UserService(
            UserRepository userRepository,
            OtpService otpService
    ) {
        this.userRepository = userRepository;
        this.otpService = otpService;
    }

    // Step 1: Send OTP for registration
    public void sendRegisterOtp(RegisterRequest request) {

        String phoneNumber = request.getPhoneNumber().trim();

        if (userRepository.existsByPhoneNumber(phoneNumber)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Phone number already registered. Please login."
            );
        }

        otpService.generateOtp(phoneNumber, "REGISTER");
    }

    // Step 2: Verify registration OTP and create user
    public User verifyRegisterOtp(
            RegisterRequest request,
            String otp
    ) {

        String phoneNumber = request.getPhoneNumber().trim();

        if (userRepository.existsByPhoneNumber(phoneNumber)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Phone number already registered. Please login."
            );
        }

        System.out.println("OTP verification started...");

        otpService.verifyOtp(phoneNumber, otp, "REGISTER");

        System.out.println("OTP verified successfully!");

        User user = new User();

        user.setName(request.getName().trim());
        user.setPhoneNumber(phoneNumber);
        user.setRole("CUSTOMER");
        user.setVerified(true);

        System.out.println("Saving user to MongoDB...");

        User savedUser = userRepository.save(user);

        System.out.println("USER SAVED SUCCESSFULLY!");
        System.out.println(savedUser);

        return savedUser;
    }

    // Step 3: Send OTP for existing user login
    public void sendLoginOtp(String phoneNumber) {

        phoneNumber = phoneNumber.trim();

        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Phone number is not registered. Please register."
                ));

        if (!user.isVerified()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Please complete registration first."
            );
        }

        otpService.generateOtp(phoneNumber, "LOGIN");
    }

    // Step 4: Verify login OTP
    public User verifyLoginOtp(
            String phoneNumber,
            String otp
    ) {

        phoneNumber = phoneNumber.trim();

        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found. Please register."
                ));

        if (!user.isVerified()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Your phone number is not verified."
            );
        }

        otpService.verifyOtp(phoneNumber, otp, "LOGIN");

        return user;
    }
}
