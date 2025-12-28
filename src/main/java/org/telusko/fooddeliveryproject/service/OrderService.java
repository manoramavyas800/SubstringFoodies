package org.telusko.fooddeliveryproject.service;

import org.telusko.fooddeliveryproject.dto.OrderDto;

import org.telusko.fooddeliveryproject.dto.OrderPlaceRequest;
import org.telusko.fooddeliveryproject.model.Role.OrderStatus;


import java.util.List;

public interface OrderService {

    OrderDto placeOrder(OrderPlaceRequest orderPlaceRequest);

    List<OrderDto> getOrders();

    List<OrderDto> getOrderByRestaurant(String restaurantId);

    List<OrderDto> getOrderByUser(String userId);

    List<OrderDto> getOrderByDeliveryBoy(String deliveryBoyId);

    OrderDto tractOrder(String orderId);

    OrderDto cancelOrder(String orderId);

    OrderDto updateOrderStataus(String orderId, OrderStatus orderStatus);

}
