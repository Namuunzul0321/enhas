package com.shop.ecommerce.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.shop.ecommerce.model.User;

public interface UserRepository extends MongoRepository<User, String> {
    User findByEmail(String email);
}

