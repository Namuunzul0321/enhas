package com.shop.ecommerce.config;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.shop.ecommerce.model.User;
import com.shop.ecommerce.repository.UserRepository;
import com.shop.ecommerce.service.CartService;

import jakarta.servlet.http.HttpSession;
//buh controller-d niitleg ugugdul damjuulah
@ControllerAdvice
public class GlobalControllerAdvice {

    @Autowired
    private CartService cartService;

    // ---- CART COUNT ----
    @ModelAttribute
    public void addCartCount(Model model, HttpSession session) {
        int qty = cartService.getTotalQuantity(session);
        model.addAttribute("cartCount", qty);
    }

    @Autowired
    private UserRepository userRepository;

    // ---- AUTH + USER INFO ----
    @ModelAttribute
    public void globalAttributes(Model model, Principal principal) {

        // principal != null bolon anonymousUser bish uyd login hiisen gej uzne
        boolean isAuth = principal != null
                && principal.getName() != null
                && !"anonymousUser".equals(principal.getName());

        model.addAttribute("isAuthenticated", isAuth);

        if (isAuth) {
            String email = principal.getName();
            model.addAttribute("username", email);

            User user = userRepository.findByEmail(email);
            model.addAttribute("isAdmin", user != null && user.isAdmin());
        } else {
            model.addAttribute("username", null);
            model.addAttribute("isAdmin", false);
        }
    }
}
