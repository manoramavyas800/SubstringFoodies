package org.telusko.fooddeliveryproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.telusko.fooddeliveryproject.model.DeliveryEarning;
import org.telusko.fooddeliveryproject.model.User;

import java.util.List;


public interface DeliveryEarningRepository extends JpaRepository<DeliveryEarning, Long> {


    List<DeliveryEarning> findByDeliveryBoy(User deliveryBoy);


}
