package com.shop.ecommerce.controller;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.shop.ecommerce.model.CartItem;
import com.shop.ecommerce.model.Order;
import com.shop.ecommerce.model.OrderItem;
import com.shop.ecommerce.repository.OrderRepository;
import com.shop.ecommerce.service.CartService;

import jakarta.servlet.http.HttpSession;

//tulburiin heseg, zahialga uusgeh
@Controller
public class CheckoutController {

    private final CartService cartService;
    private final OrderRepository orderRepository;

    public CheckoutController(CartService cartService, OrderRepository orderRepository) {
        this.cartService = cartService;
        this.orderRepository = orderRepository;
    }

    @GetMapping("/checkout")
    public String checkout(Model model, HttpSession session) {
        // Collection<CartItem> → List<CartItem> хөрвүүлэлт
        List<CartItem> items = new ArrayList<>(cartService.getCartItems(session));
        double totalPrice = cartService.getTotalPrice(session);

        model.addAttribute("items", items);
        model.addAttribute("totalPrice", totalPrice);

        return "checkout";
    }

    // Tulbur batalgaajuulah
    @PostMapping("/cart/confirm-payment")
    public String confirmPayment(
            @RequestParam("paidProductIds") List<String> paidProductIds,
            HttpSession session,
            Principal principal
    ) {
        // hereglegchiin medeelliig avah
        String userId = principal.getName(); // username
        String userName = "User FullName";
        String userEmail = "user@example.com";

        // Sagsnii baraag Collection → List bolgon avah
        List<CartItem> cartItems = new ArrayList<>(cartService.getCartItems(session));

        // CartItem-g OrderItem bolgoh
        List<OrderItem> orderItems = cartItems.stream()
                .filter(item -> paidProductIds.contains(item.getProductId()))
                .map(item -> {
                    OrderItem oi = new OrderItem();
                    oi.setProductId(item.getProductId());
                    oi.setName(item.getName());  //jinhene buteegdehuunii ner
                    oi.setQuantity(item.getQuantity());
                    oi.setPrice(item.getPrice());
                    return oi;
                }).collect(Collectors.toList());

        // Order uusgej hadgalah
        Order order = new Order();
        order.setUserId(userId);
        order.setUserName(userName);
        order.setUserEmail(userEmail);
        order.setItems(orderItems);
        // Tulburiin niilber zuv esehiig shalgana
        double totalPaid = orderItems.stream().mapToDouble(oi -> oi.getPrice() * oi.getQuantity()).sum();
        order.setTotalPrice(totalPaid);
        order.setOrderDate(java.time.LocalDateTime.now());

        orderRepository.save(order);

        // Tulbur batalgaajsanii daraa sags tseverleh
        cartService.clearCart(session);

        // Amjilttai tulbur hiigdsen huudasruu yvuulah
        return "payment-success";
    }
}






