package com.fooddelivery.repository;

import com.fooddelivery.entity.FoodOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodOrderRepository
        extends JpaRepository<FoodOrder, Long> {
}