package org.telusko.fooddeliveryproject.service;

import org.telusko.fooddeliveryproject.dto.FoodItemDto;
import java.util.List;

public interface FoodItemService {
    FoodItemDto addFood(FoodItemDto foodItemDto);

    FoodItemDto updateFood(Long foodId, FoodItemDto foodItemDto);

    void deleteFood(Long foodId);

    List<FoodItemDto> getAllFoods();

    List<FoodItemDto> getFoodsByRestaurant(String restaurantId);

    FoodItemDto getFoodById(Long foodId);
}

