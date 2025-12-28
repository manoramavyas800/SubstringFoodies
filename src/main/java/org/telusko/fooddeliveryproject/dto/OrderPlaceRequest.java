package org.telusko.fooddeliveryproject.dto;

import lombok.*;
import org.telusko.fooddeliveryproject.model.Role.OrderStatus;
import org.telusko.fooddeliveryproject.model.Role.PayMentStatus;
import org.telusko.fooddeliveryproject.model.Role.PaymentMode;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@ToString
public class OrderPlaceRequest
{
    private String userId;
    private String restaurantId;
    private Long addressId;
    private OrderStatus status = OrderStatus.PLACED;
    private LocalDateTime orderedAt = LocalDateTime.now();
    private PayMentStatus paymentStatus = PayMentStatus.NOT_PAID;
    private PaymentMode paymentMode;
    private  String aboutThisOrder;

}
