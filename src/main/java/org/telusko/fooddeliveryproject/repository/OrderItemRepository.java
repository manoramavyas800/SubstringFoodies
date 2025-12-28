package org.telusko.fooddeliveryproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.telusko.fooddeliveryproject.model.Order;
import org.telusko.fooddeliveryproject.model.OrderItem;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    List<OrderItem> findByOrder(Order order);

}
