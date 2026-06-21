package com.fooddelivery.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class MenuItemRequest {

    private String name;
    private BigDecimal price;
    private Long restaurantId;
}