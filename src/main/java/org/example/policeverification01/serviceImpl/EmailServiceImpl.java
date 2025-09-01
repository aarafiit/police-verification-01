package org.example.policeverification01.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.policeverification01.service.EmailService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.resetLink}")
    private String resetLink;

    @Override
    public void sendEmail(String to, String token) {
        String fullResetLink = resetLink + token;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Password Reset Request");
        message.setText("Click here to reset your password: " + fullResetLink);
        mailSender.send(message);
    }
}
