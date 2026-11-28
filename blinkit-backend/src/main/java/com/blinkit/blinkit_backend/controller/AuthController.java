
package com.blinkit.blinkit_backend.controller;

import com.blinkit.blinkit_backend.dto.RegisterRequest;
import com.blinkit.blinkit_backend.dto.SendOtpRequest;
import com.blinkit.blinkit_backend.dto.VerifyOtpRequest;
import com.blinkit.blinkit_backend.entity.User;
import com.blinkit.blinkit_backend.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // 1. Send OTP for registration
    @PostMapping("/register/send-otp")
    public ResponseEntity<?> sendRegisterOtp(
            @Valid @RequestBody RegisterRequest request
    ) {

        userService.sendRegisterOtp(request);

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Registration OTP generated successfully"
                )
        );
    }

    // 2. Verify registration OTP
    @PostMapping("/register/verify-otp")
    public ResponseEntity<?> verifyRegisterOtp(
            @Valid @RequestBody VerifyOtpRequest request,
            @RequestParam String name
    ) {

        RegisterRequest registerRequest = new RegisterRequest();

        registerRequest.setName(name);
        registerRequest.setPhoneNumber(request.getPhoneNumber());

        User user = userService.verifyRegisterOtp(
                registerRequest,
                request.getOtp()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(
                Map.of(
                        "message", "Registration successful",
                        "userId", user.getId(),
                        "name", user.getName(),
                        "phoneNumber", user.getPhoneNumber(),
                        "role", user.getRole(),
                        "verified", user.isVerified()
                )
        );
    }

    // 3. Send OTP for login
    @PostMapping("/login/send-otp")
    public ResponseEntity<?> sendLoginOtp(
            @Valid @RequestBody SendOtpRequest request
    ) {

        userService.sendLoginOtp(request.getPhoneNumber());

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Login OTP generated successfully"
                )
        );
    }

    // 4. Verify login OTP
    @PostMapping("/login/verify-otp")
    public ResponseEntity<?> verifyLoginOtp(
            @Valid @RequestBody VerifyOtpRequest request
    ) {

        User user = userService.verifyLoginOtp(
                request.getPhoneNumber(),
                request.getOtp()
        );

        return ResponseEntity.ok(
                Map.of(
                        "message", "Login successful",
                        "userId", user.getId(),
                        "name", user.getName(),
                        "phoneNumber", user.getPhoneNumber(),
                        "role", user.getRole()
                )
        );
    }
}
