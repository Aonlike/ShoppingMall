package com.martin.cart_service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.*;
import com.martin.cart_service.model.CartItem;

@Service
public class CartService {

    private final List<CartItem> cart = new ArrayList<>();
    private final RestTemplate restTemplate;

    public CartService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<CartItem> addItem(CartItem item) {

        String url = "http://localhost:8080/products/" + item.getProductId();

        try {

            Object response = restTemplate.getForObject(url, Object.class);

            if (response == null) {
                throw new RuntimeException("Product with ID " + item.getProductId() + " not found!");
            }
        } catch (Exception e) {
            System.out.println("LOG: Product Service is down, but adding to cart anyway: " + e.getMessage());
        }

        cart.add(item);
        return cart;
    }

    public List<CartItem> getCart() {
        return cart;
    }
}