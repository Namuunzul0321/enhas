package com.shop.ecommerce.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.shop.ecommerce.model.Product;
import com.shop.ecommerce.model.User;
import com.shop.ecommerce.repository.UserRepository;
import com.shop.ecommerce.service.AnnouncementService;
import com.shop.ecommerce.service.ProductService;


@Controller
public class HomeController {

    private final ProductService productService;
    private final AnnouncementService announcementService;
    private final UserRepository userRepository;

    public HomeController(
            ProductService productService,
            AnnouncementService announcementService,
            UserRepository userRepository
    ) {
        this.productService = productService;
        this.announcementService = announcementService;
        this.userRepository = userRepository;
    }

    @GetMapping("/home")
    public String home(Model model, Principal principal) {

        List<Product> list = productService.getAll();
        String announcement = announcementService.getCurrent();

        model.addAttribute("products", list);
        model.addAttribute("announcement", announcement);

        boolean isAdmin = false;

        if (principal != null) {
            User u = userRepository.findByEmail(principal.getName());
            if (u != null) isAdmin = u.isAdmin();
        }

        model.addAttribute("isAdmin", isAdmin);

        return "home";
    }


    @PostMapping("/announcement")
    public String updateAnnouncement(@RequestParam String text) {
        announcementService.update(text);
        return "redirect:/home";
    }

    @PostMapping("/product")
    public String addProduct(Product product) {
        productService.save(product);
        return "redirect:/home";
    }
}
