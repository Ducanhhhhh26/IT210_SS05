package com.example.ss05001.controller;

import com.example.ss05001.model.OrderDetail;
import com.example.ss05001.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/bai5")
public class DishDetailController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/order")
    public String showOrderForm(Model model) {
        return "bai5/order-form";
    }

    @PostMapping("/order")
    public String processOrder(@RequestParam("dishId") int dishId,
                               @RequestParam("quantity") int quantity,
                               Model model) {
        try {
            OrderDetail orderDetail = orderService.processOrder(dishId, quantity);
            model.addAttribute("order", orderDetail);
            return "bai5/order-result";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "bai5/order-error";
        }
    }
}
