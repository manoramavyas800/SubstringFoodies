package org.telusko.fooddeliveryproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.telusko.fooddeliveryproject.model.Cart;
import org.telusko.fooddeliveryproject.model.CartItem;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, String> {

    List<CartItem> findByCart(Cart cart);

}
