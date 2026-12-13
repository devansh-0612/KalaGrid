package com.kalagrid.payment_service.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentSuccessEvent {
    private Long bookingId;

    private Long paymentId;

    private String razorpayPaymentId;

    private String razorpayOrderId;

    private String status;
}
