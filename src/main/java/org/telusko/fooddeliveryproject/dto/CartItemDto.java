package org.telusko.fooddeliveryproject.dto;


import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItemDto {
    private String cartItemId;
    private FoodItemDto foodItem;
    private int quantity;
}
