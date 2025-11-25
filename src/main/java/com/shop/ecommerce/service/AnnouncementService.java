package com.shop.ecommerce.service;

import org.springframework.stereotype.Service;

import com.shop.ecommerce.model.Announcement;
import com.shop.ecommerce.repository.AnnouncementRepository;

//logic uil ajillagaa
//zar medeelel avah, hadgalah
@Service
public class AnnouncementService {
    private final AnnouncementRepository repo;
    public AnnouncementService(AnnouncementRepository repo) { this.repo = repo; }

    public String getCurrent() {
        var list = repo.findAll();
        return list.isEmpty() ? "" : list.get(0).getText();
    }

    public void update(String text) {
        var list = repo.findAll();
        Announcement a = list.isEmpty() ? new Announcement() : list.get(0);
        a.setText(text);
        repo.save(a);
    }
}


