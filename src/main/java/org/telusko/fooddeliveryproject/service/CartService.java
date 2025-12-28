package org.telusko.fooddeliveryproject.service;

import org.telusko.fooddeliveryproject.dto.AddItemToCartRequest;
import org.telusko.fooddeliveryproject.dto.CartDto;
import org.telusko.fooddeliveryproject.dto.CartItemDto;
import org.telusko.fooddeliveryproject.model.CartItem;

import java.util.List;
public interface CartService {

    CartDto addItemToCart(AddItemToCartRequest addItemToCartRequest);

    CartDto getCart(String userId);

    CartDto removeItemFromCart(String cartItemId, String userId);

    List<CartItem> getCartItems(String userId);

    void clearCart(String userId);
}


