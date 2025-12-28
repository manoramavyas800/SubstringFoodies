package org.telusko.fooddeliveryproject.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.telusko.fooddeliveryproject.model.FoodItem;
import org.telusko.fooddeliveryproject.model.Restaurant;

import java.util.List;

public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
    List<FoodItem> findByRestaurant(Restaurant restaurant);
}
