package com.martin.cart_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.martin.cart_service.model.CartItem;
import com.martin.cart_service.service.CartService;


@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService service;

    @Autowired
    public CartController(CartService service) {
        this.service = service;
    }

    @PostMapping
    public List<CartItem> addToCart(@RequestBody CartItem item) {
        return service.addItem(item);
    }

    @GetMapping
    public List<CartItem> viewCart() {
        return service.getCart();
    }
}
