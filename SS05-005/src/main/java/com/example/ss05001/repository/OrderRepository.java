package com.example.ss05001.repository;

import com.example.ss05001.model.Dish;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class OrderRepository {
    private List<Dish> dishes = new ArrayList<>();

    public OrderRepository() {
        dishes.add(new Dish(1, "Phở Bò", 50.0, true));
        dishes.add(new Dish(2, "Bún Chả", 40.0, true));
        dishes.add(new Dish(3, "Bánh Mì", 20.0, true));
    }

    public Dish findDishById(int id) {
        return dishes.stream().filter(d -> d.getId() == id).findFirst().orElse(null);
    }
}
