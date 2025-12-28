package org.telusko.fooddeliveryproject.dto;


import lombok.*;


import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartDto {
    private String cartId;
    private String userId;
    private List<CartItemDto> items;
}
