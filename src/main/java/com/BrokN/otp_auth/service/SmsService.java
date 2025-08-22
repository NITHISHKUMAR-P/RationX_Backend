package com.BrokN.otp_auth.service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

// SMS Service (Using Twilio)
@Service
public class SmsService {

    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.auth.token}")
    private String authToken;

    @Value("${twilio.phone.number}")
    private String twilioPhoneNumber;

    public void sendOtp(String phoneNumber, String otp) {
        Twilio.init(accountSid, authToken);

        // Ensure correct format
        String formattedPhone = phoneNumber.startsWith("+") ? phoneNumber : "+" + phoneNumber;

        Message.creator(
                new com.twilio.type.PhoneNumber(formattedPhone),   // user phone
                new com.twilio.type.PhoneNumber(twilioPhoneNumber), // your Twilio number
                "Your OTP code is: " + otp
        ).create();
    }
}


