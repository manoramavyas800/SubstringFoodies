package org.telusko.fooddeliveryproject.service;

import org.telusko.fooddeliveryproject.dto.DeliveryEearningDto;

import java.util.List;


public interface DeliveryEearning {

    List<DeliveryEearningDto> getDeliveryEarningByDeliveryBoy(String deliveryBoyId);

}
