package org.telusko.fooddeliveryproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.telusko.fooddeliveryproject.model.Order;
import org.telusko.fooddeliveryproject.model.Restaurant;
import org.telusko.fooddeliveryproject.model.User;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, String> {

    @Query("SELECT o FROM Order o WHERE o.restaurant.id = ?1")
    List<Order> findByRestaurantId(String restaurantId);

    @Query("SELECT o FROM Order o WHERE o.user.id = ?1")
    List<Order> findByUserId(String userId);

    @Query("SELECT o FROM Order o WHERE o.deliveryBoy.id = ?1")
    List<Order> findByDeliveryBoyId(String deliveryBoyId);
}