package com.nitesh.ecommerce.controller;

import com.nitesh.ecommerce.entity.CartItem;
import com.nitesh.ecommerce.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @PostMapping
    public CartItem addToCart(@RequestBody CartItem item) {
        return service.addToCart(item);
    }

    @GetMapping
    public List<CartItem> getCartItems() {
        return service.getCartItems();
    }

    @DeleteMapping("/{id}")
    public String removeItem(@PathVariable Long id) {
        service.removeItem(id);
        return "Item Removed";
    }
}