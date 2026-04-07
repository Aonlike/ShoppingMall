package com.martin.shopify.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.martin.shopify.model.Product;
import com.martin.shopify.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.save(product);
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }
}
