package com.fooddelivery.dto;

import com.fooddelivery.entity.OrderStatus;
import lombok.Data;

@Data
public class StatusUpdateRequest {

    private OrderStatus status;
}