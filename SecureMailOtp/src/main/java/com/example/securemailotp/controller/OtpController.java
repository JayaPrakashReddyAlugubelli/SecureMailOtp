package com.example.securemailotp.controller;

import com.example.securemailotp.service.OtpService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/otp")
public class OtpController {
    
    private static final Logger logger = LogManager.getLogger(OtpController.class);
    
    @Autowired
    private OtpService otpService;
    
    @PostMapping("/send")
    public String sendOtp(@RequestBody String email) {
        logger.info("Received OTP request for email: {}", email);
        
        try {
            String otp = otpService.generateAndSendOtp(email);
            logger.info("OTP sent successfully for email: {}", email);
            return "OTP successfully sent to your mail id " + email + " -- " + otp;
            
        } catch (Exception e) {
            logger.error("Failed to send OTP for email: {}", email, e);
            return "Error: " + e.getMessage();
        }
    }
} 