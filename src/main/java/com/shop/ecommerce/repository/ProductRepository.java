package com.shop.ecommerce.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.shop.ecommerce.model.Product;

public interface ProductRepository extends MongoRepository<Product, String> {
}
