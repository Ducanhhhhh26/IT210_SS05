package com.example.ss05001.service;

import com.example.ss05001.model.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DishService {

    public List<Dish> getDishes() {
        List<Dish> dishes = new ArrayList<>();
        dishes.add(new Dish(1, "Phở bò", 50000, true));
        dishes.add(new Dish(2, "Bún chả", 40000, false));
        dishes.add(new Dish(3, "Cơm rang dưa bò", 45000, true));
        dishes.add(new Dish(4, "Bánh mì pate", 20000, false));
        return dishes;
    }
}
