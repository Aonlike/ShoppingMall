package com.martin.shopify.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.martin.shopify.model.Product;
import com.martin.shopify.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product save(Product product) {
        return repo.save(product);
    }

    public List<Product> getAll() {
        return repo.findAll();
    }
}