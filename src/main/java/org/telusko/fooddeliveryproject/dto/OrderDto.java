package org.telusko.fooddeliveryproject.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.telusko.fooddeliveryproject.model.Address;
import org.telusko.fooddeliveryproject.model.Restaurant;
import org.telusko.fooddeliveryproject.model.Role.OrderStatus;
import org.telusko.fooddeliveryproject.model.Role.PayMentStatus;
import org.telusko.fooddeliveryproject.model.Role.PaymentMode;
import org.telusko.fooddeliveryproject.model.User;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDto {


    private String id;
    private UserDto user;
    private RestaurantDto restaurant;
    private AddressDto address;
    private int totalAmount;
    private OrderStatus status = OrderStatus.PLACED;
    private LocalDateTime orderedAt;
    private LocalDateTime deliveryTime;
    private UserDto deliveryBoy;
    private List<OrderItemDto> orderItems = new ArrayList<>();
    private PayMentStatus paymentStatus;
    private PaymentMode paymentMode;
    private String paymentId;
    private  String razorpayOrderId;
}
