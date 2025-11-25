package com.shop.ecommerce.service;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shop.ecommerce.model.CartItem;
import com.shop.ecommerce.model.Order;
import com.shop.ecommerce.model.OrderItem;
import com.shop.ecommerce.model.Product;
import com.shop.ecommerce.repository.OrderRepository;

import jakarta.servlet.http.HttpSession;
//sags uil ajillagaa

@Service
public class CartService {

    @Autowired
    private OrderRepository orderRepository;

    public static final String CART_SESSION_KEY = "CART_SESSION";

    @SuppressWarnings("unchecked")
    private Map<String, CartItem> getCartMap(HttpSession session) {
        Object c = session.getAttribute(CART_SESSION_KEY);
        if (c == null) {
            Map<String, CartItem> map = new LinkedHashMap<>();
            session.setAttribute(CART_SESSION_KEY, map);
            return map;
        }
        return (Map<String, CartItem>) c;
    }

    public void addToCart(HttpSession session, Product p, int qty) {
        Map<String, CartItem> map = getCartMap(session);
        CartItem item = map.get(p.getId());
        if (item == null) {
            item = new CartItem(p.getId(), p.getName(), p.getImageUrl(), p.getPrice(), qty);
            map.put(p.getId(), item);
        } else {
            item.setQuantity(item.getQuantity() + qty);
        }
        session.setAttribute(CART_SESSION_KEY, map);
    }

    public Collection<CartItem> getCartItems(HttpSession session) {
        return getCartMap(session).values();
    }

    public int getTotalQuantity(HttpSession session) {
        return getCartMap(session).values().stream().mapToInt(CartItem::getQuantity).sum();
    }

    public double getTotalPrice(HttpSession session) {
        return getCartMap(session).values().stream().mapToDouble(CartItem::getTotal).sum();
    }

    public void updateQuantity(HttpSession session, String productId, int newQty) {
        Map<String, CartItem> map = getCartMap(session);
        CartItem item = map.get(productId);
        if (item != null) {
            if (newQty <= 0) {
                map.remove(productId);
            } else {
                item.setQuantity(newQty);
            }
        }
        session.setAttribute(CART_SESSION_KEY, map);
    }

    public void removeItem(HttpSession session, String productId) {
        Map<String, CartItem> map = getCartMap(session);
        map.remove(productId);
        session.setAttribute(CART_SESSION_KEY, map);
    }

    public void clearCart(HttpSession session) {
        session.removeAttribute(CART_SESSION_KEY);
    }

public void confirmPayment(List<String> paidProductIds, HttpSession session, String userId, String userName, String userEmail) {
    // Sagsnii baraag shuuh
    List<CartItem> cartItems = getCartItems(session).stream()
            .filter(item -> paidProductIds.contains(item.getProductId()))
            .toList();

    double total = cartItems.stream().mapToDouble(CartItem::getTotal).sum();

    // CartItem-g OrderItem bolgoh
    List<OrderItem> orderItems = cartItems.stream().map(item -> {
        OrderItem oi = new OrderItem();
        oi.setProductId(item.getProductId());
        oi.setName(item.getName());  // jinhene buteegdehuunii ner
        oi.setQuantity(item.getQuantity());
        oi.setPrice(item.getPrice());
        return oi;
    }).toList();

    // Order uusgej hadgalah
    Order order = new Order();
    order.setUserId(userId);
    order.setUserName(userName);
    order.setUserEmail(userEmail);
    order.setItems(orderItems);
    order.setTotalPrice(total);
    order.setOrderDate(java.time.LocalDateTime.now());

    orderRepository.save(order);

    // Sagsnaas tulbur tulugdsun baraag ustgah
    for (String pid : paidProductIds) {
        removeItem(session, pid);
    }
}
}
