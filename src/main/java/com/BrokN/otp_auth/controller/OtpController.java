package com.BrokN.otp_auth.controller;




import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.BrokN.otp_auth.service.EmailService;
import com.BrokN.otp_auth.service.OtpService;
import com.BrokN.otp_auth.service.SmsService;

@RestController
@RequestMapping("/otp")
@CrossOrigin(origins = "http://localhost:5173")
public class OtpController {

    @Autowired
    private OtpService otpService;

//    @Autowired
//    private EmailService emailService;

    @Autowired
    private SmsService smsService;


    @PostMapping("/send/sms")
    public ResponseEntity<Map<String, String>> sendOtpSms(@RequestParam String phone) {
        String otp = otpService.generateOtp(phone);
        smsService.sendOtp(phone, otp);
        return ResponseEntity.ok(Map.of("message", "OTP sent successfully"));
    }


    @PostMapping("/verify")
    public ResponseEntity<Map<String, String>> verifyOtp(@RequestParam String key, @RequestParam String otp) {
        boolean isValid = otpService.validateOtp(key, otp);
        if (isValid) {
            return ResponseEntity.ok(Map.of("message", "OTP Verified Successfully"));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Invalid OTP"));
    }

//    @PostMapping("/send/email")
//    public String sendOtpEmail(@RequestParam String email) {
//        String otp = otpService.generateOtp(email);
//        emailService.sendOtp(email, otp);
//        return "OTP sent to email your email. Please check your email."+ otp;
//    }

}

