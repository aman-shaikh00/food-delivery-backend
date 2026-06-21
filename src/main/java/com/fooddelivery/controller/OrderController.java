package com.fooddelivery.controller;

import com.fooddelivery.dto.OrderRequest;
import com.fooddelivery.dto.StatusUpdateRequest;
import com.fooddelivery.entity.FoodOrder;
import com.fooddelivery.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public FoodOrder placeOrder(
            @RequestBody OrderRequest request) {

        return orderService.placeOrder(request);
    }

    @GetMapping
    public List<FoodOrder> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public FoodOrder getOrder(
            @PathVariable Long id) {

        return orderService.getOrder(id);
    }

    @PutMapping("/{id}/status")
    public FoodOrder updateStatus(
            @PathVariable Long id,
            @RequestBody StatusUpdateRequest request) {

        return orderService.updateStatus(
                id,
                request.getStatus()
        );
    }
}