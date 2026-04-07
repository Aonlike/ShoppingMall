package com.martin.shopify.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.martin.shopify.model.Product;
import com.martin.shopify.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product save(Product product) {

        return repository.save(product);
    }

    public List<Product> getAll() {
        return repository.findAll();
    }
}