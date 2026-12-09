
package com.shopeasy.controller;

import com.shopeasy.entity.Order;
import com.shopeasy.entity.OrderItem;
import com.shopeasy.entity.Product;
import com.shopeasy.repository.OrderItemRepository;
import com.shopeasy.service.OrderService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = {
    "http://localhost:3000",
    "http://localhost:3001"
})
public class OrderController {

    private final OrderService orderService;
    private final OrderItemRepository orderItemRepository;

    public OrderController(
            OrderService orderService,
            OrderItemRepository orderItemRepository) {

        this.orderService = orderService;
        this.orderItemRepository = orderItemRepository;
    }

    @PostMapping("/{userId}/place")
    public ResponseEntity<?> placeOrder(
            @PathVariable Long userId,
            @RequestBody Map<String, String> data) {

        try {
            String paymentMethod = data.get("paymentMethod");

            Order order = orderService.placeOrder(
                    userId, paymentMethod
            );

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Order placed successfully");
            response.put("orderId", order.getId());
            response.put("totalAmount", order.getTotalAmount());
            response.put("status", order.getStatus());
            response.put("paymentMethod", order.getPaymentMethod());

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                Map.of("message", e.getMessage())
            );
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getUserOrders(
            @PathVariable Long userId) {

        try {
            List<Order> orders =
                    orderService.getUserOrders(userId);

            List<Map<String, Object>> response =
                    new ArrayList<>();

            for (Order order : orders) {

                List<OrderItem> orderItems =
                        orderItemRepository.findByOrderId(
                                order.getId()
                        );

                List<Map<String, Object>> items =
                        new ArrayList<>();

                for (OrderItem item : orderItems) {

                    Product product = item.getProduct();

                    Map<String, Object> productData =
                            new HashMap<>();

                    productData.put("productId", product.getId());
                    productData.put("name", product.getName());
                    productData.put("imageUrl", product.getImageUrl());
                    productData.put("quantity", item.getQuantity());
                    productData.put("price", item.getPrice());

                    items.add(productData);
                }

                Map<String, Object> orderData =
                        new HashMap<>();

                orderData.put("orderId", order.getId());
                orderData.put("totalAmount", order.getTotalAmount());
                orderData.put("status", order.getStatus());
                orderData.put("paymentMethod", order.getPaymentMethod());
                orderData.put("createdAt", order.getCreatedAt());
                orderData.put("items", items);

                response.add(orderData);
            }

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                Map.of("message", e.getMessage())
            );
        }
    }
}
