package com.nitesh.ecommerce.controller;

import com.nitesh.ecommerce.entity.Order;
import com.nitesh.ecommerce.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/{totalAmount}")
    public Order placeOrder(@PathVariable Double totalAmount) {
        return service.placeOrder(totalAmount);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return service.getAllOrders();
    }
}