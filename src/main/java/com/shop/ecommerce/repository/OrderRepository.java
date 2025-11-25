package com.shop.ecommerce.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.shop.ecommerce.model.Order;

//zahialga unshih, zasah, hadgalah buh CRUD uildel. orders collects deer orders hadgalah
@Repository
public interface OrderRepository extends MongoRepository<Order, String> {
}

