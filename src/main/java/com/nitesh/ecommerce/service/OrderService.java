package com.nitesh.ecommerce.service;

import com.nitesh.ecommerce.entity.Order;
import com.nitesh.ecommerce.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order placeOrder(Double totalAmount) {

        Order order = new Order();
        order.setTotalAmount(totalAmount);
        order.setOrderDate(LocalDateTime.now());

        return repository.save(order);
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }
}
