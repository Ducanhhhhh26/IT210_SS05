package com.example.ss05001.service;

import com.example.ss05001.model.Dish;
import com.example.ss05001.model.OrderDetail;
import com.example.ss05001.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public OrderDetail processOrder(int dishId, int quantity) {
        Dish dish = orderRepository.findDishById(dishId);
        if (dish == null) {
            throw new IllegalArgumentException("Dish not found!");
        }

        double subtotal = dish.getPrice() * quantity;
        double tax = subtotal * 0.1; // 10% tax
        double total = subtotal + tax;

        return new OrderDetail(dish, quantity, subtotal, tax, total);
    }
}
