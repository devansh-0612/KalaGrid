package com.kalagrid.notification_service.consumer;

import com.kalagrid.notification_service.event.PaymentSuccessEvent;
import com.kalagrid.notification_service.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class PaymentNotificationConsumer {
    private final EmailService emailService;

    @KafkaListener(
            topics = "payment-success",
            groupId = "notification-group"
    )
    public void consumePaymentSuccess(PaymentSuccessEvent event) {

        log.info("Payment success event received!");
        log.info("Booking ID: {}", event.getBookingId());
        log.info("Payment ID: {}", event.getPaymentId());
        log.info("Razorpay Payment ID: {}", event.getRazorpayPaymentId());
        log.info("Razorpay Order ID: {}", event.getRazorpayOrderId());
        log.info("Status: {}", event.getStatus());

        // Temporary test email
        emailService.sendPaymentSuccessEmail(
                "tusharagrawal975@gmail.com",
                event.getBookingId(),
                event.getRazorpayPaymentId()
        );
    }
}
