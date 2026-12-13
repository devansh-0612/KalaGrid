package com.kalagrid.payment_service.controller;

import com.kalagrid.payment_service.dto.PaymentRequest;
import com.kalagrid.payment_service.dto.PaymentResponse;
import com.kalagrid.payment_service.dto.PaymentVerificationRequest;
import com.kalagrid.payment_service.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/orders")
    public ResponseEntity<PaymentResponse> createOrder(
            @RequestBody PaymentRequest request) throws Exception {

        return ResponseEntity.ok(paymentService.createOrder(request));
    }

    @PostMapping("/verify")
    public ResponseEntity<Boolean> verifyPayment(
            @RequestBody PaymentVerificationRequest request) throws Exception {

        return ResponseEntity.ok(
                paymentService.verifyPayment(request)
        );
    }
}
