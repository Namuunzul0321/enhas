package com.shop.ecommerce.controller;

import java.util.Collection;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.shop.ecommerce.model.CartItem;
import com.shop.ecommerce.model.Product;
import com.shop.ecommerce.service.CartService;
import com.shop.ecommerce.service.ProductService;

import jakarta.servlet.http.HttpSession;

//sags uildeluud
@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;
    private final ProductService productService;

    public CartController(CartService cartService, ProductService productService) {
        this.cartService = cartService;
        this.productService = productService;
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam String productId,
                            @RequestParam(defaultValue = "1") int qty,
                            HttpSession session) {
        Product p = productService.findById(productId);
        if (p != null) cartService.addToCart(session, p, qty);
        return "redirect:/home";
    }

    @GetMapping
    public String showCart(Model model, HttpSession session) {
        Collection<CartItem> items = cartService.getCartItems(session);
        model.addAttribute("items", items);
        model.addAttribute("totalPrice", cartService.getTotalPrice(session));
        model.addAttribute("totalQty", cartService.getTotalQuantity(session));
        return "cart";
    }

    @PostMapping("/update")
    public String updateQty(@RequestParam String productId,
                            @RequestParam int qty,
                            HttpSession session) {
        cartService.updateQuantity(session, productId, qty);
        return "redirect:/cart";
    }

    @PostMapping("/remove")
    public String removeItem(@RequestParam String productId, HttpSession session) {
        cartService.removeItem(session, productId);
        return "redirect:/cart";
    }
}
