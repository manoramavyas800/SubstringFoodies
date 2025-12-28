package org.telusko.fooddeliveryproject.playload;

public record PaymentVerifyDto(
        String razorpayOrderId,
        String razorpayPaymentId,
        String razorpaySignature
) {
}
