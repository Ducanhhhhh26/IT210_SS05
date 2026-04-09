package com.example.ss05001.controller;

import com.example.ss05001.model.Dish;
import com.example.ss05001.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class DishController {

    private final DishService dishService;

    @Autowired
    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping("/bai2/dishes")
    public String showDishes(Model model) {
        List<Dish> dishes = dishService.getDishes();
        model.addAttribute("dishes", dishes);
        return "bai2/dish-list";
    }

    @GetMapping("/bai3/edit/{id}")
    public String editDish(@PathVariable("id") int id, Model model, org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
        Dish dish = dishService.getDishById(id);
        if (dish == null) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai2/dishes";
        }
        model.addAttribute("dish", dish);
        return "bai3/edit-dish";
    }
}
