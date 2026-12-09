
package com.shopeasy.controller;

import com.shopeasy.entity.CartItem;
import com.shopeasy.service.CartService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = {
    "http://localhost:3000",
    "http://localhost:3001"
})
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(@PathVariable Long userId) {
        return cartService.getCart(userId);
    }

    @PostMapping("/{userId}/add")
    public ResponseEntity<?> addToCart(
            @PathVariable Long userId,
            @RequestBody Map<String, Integer> data) {

        try {
            Long productId = data.get("productId").longValue();
            Integer quantity = data.get("quantity");

            CartItem item = cartService.addToCart(
                userId, productId, quantity
            );

            return ResponseEntity.ok(item);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                Map.of("message", e.getMessage())
            );
        }
    }

    @PutMapping("/{userId}/update/{productId}")
    public ResponseEntity<?> updateQuantity(
            @PathVariable Long userId,
            @PathVariable Long productId,
            @RequestBody Map<String, Integer> data) {

        try {
            CartItem item = cartService.updateQuantity(
                userId, productId, data.get("quantity")
            );

            return ResponseEntity.ok(item);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                Map.of("message", e.getMessage())
            );
        }
    }

    @DeleteMapping("/{userId}/remove/{productId}")
    public ResponseEntity<?> removeFromCart(
            @PathVariable Long userId,
            @PathVariable Long productId) {

        cartService.removeFromCart(userId, productId);

        return ResponseEntity.ok(
            Map.of("message", "Product removed from cart")
        );
    }

    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<?> clearCart(@PathVariable Long userId) {

        cartService.clearCart(userId);

        return ResponseEntity.ok(
            Map.of("message", "Cart cleared successfully")
        );
    }
}
