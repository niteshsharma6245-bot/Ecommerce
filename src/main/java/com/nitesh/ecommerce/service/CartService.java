package com.nitesh.ecommerce.service;

import com.nitesh.ecommerce.entity.CartItem;
import com.nitesh.ecommerce.repository.CartItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartItemRepository repository;

    public CartService(CartItemRepository repository) {
        this.repository = repository;
    }

    public CartItem addToCart(CartItem item) {
        return repository.save(item);
    }

    public List<CartItem> getCartItems() {
        return repository.findAll();
    }

    public void removeItem(Long id) {
        repository.deleteById(id);
    }
}