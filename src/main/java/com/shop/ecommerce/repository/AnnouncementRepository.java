package com.shop.ecommerce.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.shop.ecommerce.model.Announcement;

public interface AnnouncementRepository extends MongoRepository<Announcement, String> {
}
//repository ni DB access davharga. select, insert, delete, find zereg. ugugdul hadgalah/unshih.
//Controller -> Service -> Repository