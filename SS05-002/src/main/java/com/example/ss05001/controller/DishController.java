package com.example.ss05001.controller;

import com.example.ss05001.model.Dish;
import com.example.ss05001.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/bai2")
public class DishController {

    private final DishService dishService;

    @Autowired
    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping("/dishes")
    public String showDishes(Model model) {
        List<Dish> dishes = dishService.getDishes();
        model.addAttribute("dishes", dishes);
        return "bai2/dish-list";
    }
}
