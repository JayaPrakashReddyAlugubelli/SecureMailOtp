package com.example.securemailotp.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OtpService {
    
    private static final Logger logger = LogManager.getLogger(OtpService.class);
    
    @Autowired
    private JavaMailSender mailSender;
    
    // In-memory storage for OTPs (email -> OTP)
    private final Map<String, String> otpStorage = new ConcurrentHashMap<>();
    
    public String generateAndSendOtp(String email) {
        logger.info("Generating OTP for email: {}", email);
        
        try {
            // Generate 6-digit OTP
            String otp = generateOtp();
            logger.debug("Generated OTP: {} for email: {}", otp, email);
            
            // Store OTP in memory
            otpStorage.put(email, otp);
            logger.debug("Stored OTP in memory for email: {}", email);
            
            // Send email
            sendOtpEmail(email, otp);
            logger.info("OTP email sent successfully to: {}", email);
            
            return otp;
            
        } catch (Exception e) {
            logger.error("Error generating/sending OTP for email: {}", email, e);
            throw new RuntimeException("Failed to send OTP: " + e.getMessage());
        }
    }
    
    private String generateOtp() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000); // Generates 6-digit number
        return String.valueOf(otp);
    }
    
    private void sendOtpEmail(String email, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Your OTP Code");
        message.setText("Your OTP code is: " + otp );
        
        logger.debug("Sending email to: {} with OTP: {}", email, otp);
        mailSender.send(message);
    }
    
    public String getStoredOtp(String email) {
        return otpStorage.get(email);
    }
    
    public void clearOtp(String email) {
        otpStorage.remove(email);
        logger.debug("Cleared OTP for email: {}", email);
    }
    
    public Map<String, String> getAllOtps() {
        return new ConcurrentHashMap<>(otpStorage);
    }
} 