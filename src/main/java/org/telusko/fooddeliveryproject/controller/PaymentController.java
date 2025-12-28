package org.telusko.fooddeliveryproject.controller;

import org.springframework.beans.factory.annotation.Value;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.telusko.fooddeliveryproject.exaption.ResourceNotFoundException;
import org.telusko.fooddeliveryproject.model.Order;
import org.telusko.fooddeliveryproject.model.Role.PayMentStatus;
import org.telusko.fooddeliveryproject.playload.PaymentVerifyDto;
import org.telusko.fooddeliveryproject.repository.OrderRepository;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    @Value("${razorpay.key_id}")
    private String razorpayKeyId;

    @Value("${razorpay.key_secret}")
    private String razorpayKeySecret;

    @Autowired
    private OrderRepository orderRepository;

    // 1. Create Razorpay order
    @PostMapping("/{orderId}")
    public ResponseEntity<?> createPaymentOrder(@PathVariable String orderId) throws RazorpayException {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

        RazorpayClient razorpayClient = new RazorpayClient(razorpayKeyId, razorpayKeySecret);

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("amount", order.getTotalAmount() * 100); // amount in paise
        jsonObject.put("currency", "INR");
        jsonObject.put("receipt", order.getId());

        com.razorpay.Order razorpayOrder = razorpayClient.orders.create(jsonObject);

        // Save Razorpay order ID in your order table
        order.setRazorpayOrderId(razorpayOrder.get("id"));
        orderRepository.save(order);

        Map<String, String> response = Map.of(
                "razorpayOrderId", razorpayOrder.get("id"),
                "currency", razorpayOrder.get("currency").toString(),
                "amount", razorpayOrder.get("amount").toString()
        );

        return ResponseEntity.ok(response);
    }

    // 2. Verify payment
    @PostMapping("/verify/{orderId}")
    public ResponseEntity<?> verifyPayment(
            @PathVariable String orderId,
            @RequestBody PaymentVerifyDto paymentVerifyDto
    ) throws RazorpayException {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

        JSONObject options = new JSONObject();
        options.put("razorpay_order_id", paymentVerifyDto.razorpayOrderId());
        options.put("razorpay_payment_id", paymentVerifyDto.razorpayPaymentId());
        options.put("razorpay_signature", paymentVerifyDto.razorpaySignature());

        boolean isVerified = Utils.verifyPaymentSignature(options, razorpayKeySecret);

        if (isVerified) {
            order.setPaymentStatus(PayMentStatus.PAYMENT);
            order.setPaymentId(paymentVerifyDto.razorpayPaymentId());
            orderRepository.save(order);
            return ResponseEntity.ok(Map.of("message", "Payment verified successfully"));
        } else {
            order.setPaymentStatus(PayMentStatus.NOT_PAID);
            orderRepository.save(order);
            return ResponseEntity.ok(Map.of("message", "Payment verification failed"));
        }
    }
}



