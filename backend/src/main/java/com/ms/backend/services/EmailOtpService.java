package com.ms.backend.services;


import com.ms.backend.data.EmailDetailsFormat;
import com.ms.backend.dtos.request.EmailOtpSentDto;
import com.ms.backend.entities.EmailOtp;
import com.ms.backend.mapper.EmailOtpMapper;
import com.ms.backend.repositories.EmailOtpRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class EmailOtpService {

    private final EmailOtpRepository emailOtpRepository;
    private final EmailService emailService;

    @Value("${spring.profiles.active}")
    private String currentProfile;

    public void sendOtp(EmailOtpSentDto body) {
        int otp = 1234;
        if (Objects.equals(currentProfile, "prod")) {
            otp = getRandomOtp();
            EmailDetailsFormat emailDetailsFormat = EmailDetailsFormat.builder()
                    .to(body.getEmail())
                    .subject("Email Verification - Your OTP Code")
                    .msgBody(getSimpleOtpMessageBody(otp))
                    .build();
            emailService.sendSimpleMail(emailDetailsFormat);
        }
        EmailOtp entity = EmailOtpMapper.toEntity(body, otp);
        emailOtpRepository.save(entity);
    }

    private Integer getRandomOtp() {
        return ThreadLocalRandom.current().nextInt(1000, 10000);
    }

    private String getSimpleOtpMessageBody(int otp) {
        return """
                Hello,
                
                We received a request to verify your email address.
                
                Your One-Time Password (OTP) is:
                
                """ + otp + """
                
                This OTP is valid for 5 minutes.
                Please do not share this code with anyone.
                
                If you did not request this verification,
                please ignore this email.
                
                Best Regards,
                Your Application Team
                """;
    }
}
