package com.kalagrid.notification_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendPaymentSuccessEmail(
            String toEmail,
            Long bookingId,
            String razorpayPaymentId) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("KalaGrid - Payment Successful");

        message.setText(
                "Hello,\n\n" +
                        "Your payment was successful.\n\n" +
                        "Booking ID: " + bookingId + "\n" +
                        "Payment ID: " + razorpayPaymentId + "\n\n" +
                        "Thank you for booking with KalaGrid!\n\n" +
                        "Regards,\n" +
                        "KalaGrid Team"
        );

        mailSender.send(message);
    }
}
