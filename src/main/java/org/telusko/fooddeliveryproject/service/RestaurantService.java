package org.telusko.fooddeliveryproject.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.telusko.fooddeliveryproject.dto.OrderDto;
import org.telusko.fooddeliveryproject.dto.RestaurantDto;
import org.telusko.fooddeliveryproject.model.Role.OrderStatus;


import java.util.List;

public interface RestaurantService {
    RestaurantDto addRestaurant(RestaurantDto restaurant);

    RestaurantDto updateRestaurant(RestaurantDto restaurant, String restaurantId);

    void deleteRestaurant(String restaurantId);

    RestaurantDto getRestaurant(String restaurantId);

    Page<RestaurantDto> getRestaurants(Pageable pageable);

    List<RestaurantDto> getByOwner(String ownerId);

    List<RestaurantDto> searchByName(String nameKeyword);

    List<RestaurantDto> searchByAddress(String address);

    List<RestaurantDto> getByIsActive(Boolean isActive);

    List<RestaurantDto> getByOpen(Boolean isOpen);

    List<RestaurantDto> getByIsActiveAndOpen(Boolean isActive, Boolean isOpen);

}

