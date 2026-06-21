package com.fooddelivery.service;

import com.fooddelivery.dto.MenuItemRequest;
import com.fooddelivery.entity.MenuItem;
import com.fooddelivery.entity.Restaurant;
import com.fooddelivery.repository.MenuItemRepository;
import com.fooddelivery.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final RestaurantRepository restaurantRepository;

    public MenuItem createMenuItem(
            MenuItemRequest request) {

        Restaurant restaurant =
                restaurantRepository.findById(
                                request.getRestaurantId())
                        .orElseThrow();

        MenuItem item =
                MenuItem.builder()
                        .name(request.getName())
                        .price(request.getPrice())
                        .restaurant(restaurant)
                        .build();

        return menuItemRepository.save(item);
    }

    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }
}