package org.telusko.fooddeliveryproject.service.impl;

import lombok.AllArgsConstructor;


import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.telusko.fooddeliveryproject.dto.OrderDto;
import org.telusko.fooddeliveryproject.dto.OrderPlaceRequest;
import org.telusko.fooddeliveryproject.exaption.ResourceNotFoundException;
import org.telusko.fooddeliveryproject.model.*;
import org.telusko.fooddeliveryproject.model.Role.OrderStatus;
import org.telusko.fooddeliveryproject.model.Role.PayMentStatus;
import org.telusko.fooddeliveryproject.repository.CartRepository;
import org.telusko.fooddeliveryproject.repository.OrderRepository;
import org.telusko.fooddeliveryproject.repository.RestaurantRepository;
import org.telusko.fooddeliveryproject.repository.UserRepository;
import org.telusko.fooddeliveryproject.service.CartService;
import org.telusko.fooddeliveryproject.service.OrderService;
import org.telusko.fooddeliveryproject.util.Helper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final ModelMapper mapper;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final RestaurantRepository restaurantRepository;

    @Override
    public OrderDto placeOrder(OrderPlaceRequest orderPlaceRequest) {

        User user = userRepository.findById(orderPlaceRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Cart cart = cartRepository.findByUser(user).orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        Restaurant restaurant = restaurantRepository.findById(orderPlaceRequest.getRestaurantId())
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));

        List<CartItem> cartItems = cart.getItems();
        System.out.println("size of the cart: " + cartItems.size());
        if (cartItems.isEmpty()) {
            throw new ResourceNotFoundException(
                    "Cart is empty");
        }
        // Convert cart items to order items
        Order order = new Order();
        order.setUser(user);
        order.setRestaurant(restaurant);
        order.setId(Helper.generateRandomID());
        //Address address = mapper.map(orderPlaceRequest.getAddressId(), Address.class);

        Address address = null;
        if (orderPlaceRequest.getAddressId() != null) {
            address = mapper.map(orderPlaceRequest.getAddressId(), Address.class);
        } else {
            address = new Address();
            address.setId(10098L); // default/fallback ID
        }
        order.setAddress(address);

       // if (address.getId() == null)
          //  address.setId(10098l);


        order.setAddress(address);
        order.setStatus(OrderStatus.PLACED);
        order.setOrderedAt(LocalDateTime.now());
        order.setPaymentStatus(
                PayMentStatus.NOT_PAID);
        order.setPaymentMode(
                orderPlaceRequest.getPaymentMode());

        final AtomicInteger totalAmount = new AtomicInteger(0);
        List<OrderItem> orderItems = cartItems.stream()
                .map(cartItem -> {
                    OrderItem orderItem = new OrderItem();
                    orderItem.setOrder(order);
                    orderItem.setQuantity(cartItem.getQuantity());
                    orderItem.setFoodItem(cartItem.getFoodItem());
                    totalAmount.set(totalAmount.get()
                            +( (int)( cartItem.getFoodItem().actualPrice() * cartItem.getQuantity())));

                    return orderItem;
                })
                .collect(Collectors.toList());
        order.setTotalAmount(totalAmount.get());
        order.setOrderItems(orderItems);
        orderRepository.save(order);
        // Clear user's cart
        cartService.clearCart(orderPlaceRequest.getUserId());
        return mapper.map(order, OrderDto.class);
    }

    @Override
    public List<OrderDto> getOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream()
                .map(order -> mapper.map(order, OrderDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getOrderByRestaurant(String restaurantId) {
        List<Order> orders = orderRepository.findByRestaurantId(restaurantId);
        return orders.stream()
                .map(order -> mapper.map(order, OrderDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getOrderByUser(String userId) {
        List<Order> orders = orderRepository.findByUserId(userId);
        return orders.stream()
                .map(order -> mapper.map(order, OrderDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getOrderByDeliveryBoy(String deliveryBoyId) {
        List<Order> orders = orderRepository.findByDeliveryBoyId(deliveryBoyId);
        return orders.stream()
                .map(order -> mapper.map(order, OrderDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public OrderDto tractOrder(String orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return mapper.map(order, OrderDto.class);
    }

    @Override
    public OrderDto cancelOrder(String orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(OrderStatus.CANCELLED);
        Order savedOrder = orderRepository.save(order);
        return mapper.map(savedOrder, OrderDto.class);
    }

    @Override
    public OrderDto updateOrderStataus(String orderId, OrderStatus orderStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));
        order.setStatus(orderStatus);
        Order savedOrder = orderRepository.save(order);
        return mapper.map(savedOrder, OrderDto.class);
    }
}