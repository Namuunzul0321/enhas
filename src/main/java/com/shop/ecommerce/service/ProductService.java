package com.shop.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.shop.ecommerce.model.Product;
import com.shop.ecommerce.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public Product save(Product p) {
        return repo.save(p);
    }

    public Product findById(String id) {
        return repo.findById(id).orElse(null);
    }
}
