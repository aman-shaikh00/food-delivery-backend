package com.fooddelivery.service;

import com.fooddelivery.dto.OrderItemRequest;
import com.fooddelivery.dto.OrderRequest;
import com.fooddelivery.entity.*;
import com.fooddelivery.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final FoodOrderRepository foodOrderRepository;
    private final CustomerRepository customerRepository;
    private final MenuItemRepository menuItemRepository;
    private final OrderItemRepository orderItemRepository;

    public FoodOrder placeOrder(
            OrderRequest request) {

        Customer customer =
                customerRepository.findById(
                                request.getCustomerId())
                        .orElseThrow();

        FoodOrder order =
                FoodOrder.builder()
                        .customer(customer)
                        .createdAt(LocalDateTime.now())
                        .status(OrderStatus.PLACED)
                        .totalAmount(BigDecimal.ZERO)
                        .build();

        FoodOrder savedOrder =
                foodOrderRepository.save(order);

        BigDecimal total =
                BigDecimal.ZERO;

        List<OrderItem> items =
                new ArrayList<>();

        for (OrderItemRequest itemRequest :
                request.getItems()) {

            MenuItem menuItem =
                    menuItemRepository.findById(
                                    itemRequest.getMenuItemId())
                            .orElseThrow();

            BigDecimal subtotal =
                    menuItem.getPrice()
                            .multiply(
                                    BigDecimal.valueOf(
                                            itemRequest.getQuantity()
                                    )
                            );

            OrderItem orderItem =
                    OrderItem.builder()
                            .order(savedOrder)
                            .menuItem(menuItem)
                            .quantity(itemRequest.getQuantity())
                            .subtotal(subtotal)
                            .build();

            items.add(
                    orderItemRepository.save(orderItem)
            );

            total = total.add(subtotal);
        }

        savedOrder.setItems(items);
        savedOrder.setTotalAmount(total);

        return foodOrderRepository.save(savedOrder);
    }

    public List<FoodOrder> getAllOrders() {
        return foodOrderRepository.findAll();
    }

    public FoodOrder getOrder(Long id) {
        return foodOrderRepository.findById(id)
                .orElseThrow();
    }

    public FoodOrder updateStatus(
            Long id,
            OrderStatus status) {

        FoodOrder order =
                foodOrderRepository.findById(id)
                        .orElseThrow();

        order.setStatus(status);

        return foodOrderRepository.save(order);
    }
}