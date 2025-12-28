package org.telusko.fooddeliveryproject.dto;

import jakarta.persistence.*;
import lombok.*;
import org.telusko.fooddeliveryproject.model.Restaurant;
import org.telusko.fooddeliveryproject.model.Role.FoodType;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class FoodItemDto {
    private Long id;
    private String name;
    private String description;
    private double price;
    private boolean available;
    private FoodType foodType = FoodType.VEG;
    private String imageUrl;
    private int discountAmount;
    private String restaurantId;

}

