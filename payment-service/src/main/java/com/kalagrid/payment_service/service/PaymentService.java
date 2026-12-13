package com.kalagrid.payment_service.service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.Utils;
import com.kalagrid.payment_service.dto.PaymentRequest;
import com.kalagrid.payment_service.dto.PaymentResponse;
import com.kalagrid.payment_service.dto.PaymentVerificationRequest;
import com.kalagrid.payment_service.entity.Payment;
import com.kalagrid.payment_service.event.PaymentSuccessEvent;
import com.kalagrid.payment_service.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final RazorpayClient razorpayClient;
    private final PaymentRepository paymentRepository;
    private final KafkaTemplate<String, PaymentSuccessEvent> kafkaTemplate;

    @Value("${app.razorpay.api.key-secret}")
    private String razorpayKeySecret;

    @Value("${app.kafka.topic}")
    private String paymentTopic;

    public PaymentResponse createOrder(PaymentRequest request) throws Exception {

        // Razorpay expects amount in paise
        long amountInPaise = request.getAmount()
                .multiply(BigDecimal.valueOf(100))
                .longValue();

        JSONObject orderRequest = new JSONObject();

        orderRequest.put("amount", amountInPaise);
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", "booking_" + request.getBookingId());

        Order order = razorpayClient.orders.create(orderRequest);

        Payment payment = new Payment();

        payment.setBookingId(request.getBookingId());
        payment.setRazorpayOrderId(order.get("id"));
        payment.setAmount(request.getAmount());
        payment.setStatus("CREATED");

        Payment savedPayment = paymentRepository.save(payment);

        return new PaymentResponse(
                savedPayment.getId(),
                savedPayment.getBookingId(),
                savedPayment.getRazorpayOrderId(),
                savedPayment.getStatus()
        );
    }

    public boolean verifyPayment(PaymentVerificationRequest request) throws Exception {

        JSONObject attributes = new JSONObject();

        attributes.put("razorpay_order_id", request.getRazorpayOrderId());
        attributes.put("razorpay_payment_id", request.getRazorpayPaymentId());
        attributes.put("razorpay_signature", request.getRazorpaySignature());

        boolean verified = Utils.verifyPaymentSignature(
                attributes,
                razorpayKeySecret
        );

        if (!verified) {
            return false;
        }

        Payment payment = paymentRepository
                .findByRazorpayOrderId(request.getRazorpayOrderId())
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setRazorpayPaymentId(request.getRazorpayPaymentId());
        payment.setStatus("SUCCESS");

        Payment savedPayment = paymentRepository.save(payment);

        PaymentSuccessEvent event = new PaymentSuccessEvent(
                savedPayment.getBookingId(),
                savedPayment.getId(),
                savedPayment.getRazorpayPaymentId(),
                savedPayment.getRazorpayOrderId(),
                savedPayment.getStatus()
        );

        kafkaTemplate.send(paymentTopic, event);

        return true;
    }
}
