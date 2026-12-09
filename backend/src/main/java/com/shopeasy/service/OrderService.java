
package com.shopeasy.service;

import com.shopeasy.entity.*;
import com.shopeasy.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public OrderService(
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            CartRepository cartRepository,
            UserRepository userRepository,
            ProductRepository productRepository) {

        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public Order placeOrder(Long userId, String paymentMethod) {

        AppUser user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        List<CartItem> cartItems = cartRepository.findByUserId(userId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Your cart is empty");
        }

        if (paymentMethod == null || paymentMethod.isBlank()) {
            throw new RuntimeException("Payment method is required");
        }

        BigDecimal totalAmount = BigDecimal.ZERO;

        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem cartItem : cartItems) {

            Product product = productRepository.findById(
                    cartItem.getProduct().getId()
            ).orElseThrow(() ->
                    new RuntimeException("Product not found"));

            int quantity = cartItem.getQuantity();

            if (product.getStock() == null ||
                    product.getStock() < quantity) {
                throw new RuntimeException(
                        "Insufficient stock for " + product.getName()
                );
            }

            BigDecimal unitPrice = product.getDiscountPrice() != null
                    ? product.getDiscountPrice()
                    : product.getPrice();

            if (unitPrice == null || unitPrice.signum() < 0) {
                throw new RuntimeException(
                        "Invalid price for " + product.getName()
                );
            }

            totalAmount = totalAmount.add(
                    unitPrice.multiply(BigDecimal.valueOf(quantity))
            );

            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(quantity);
            orderItem.setPrice(unitPrice);

            orderItems.add(orderItem);
        }

        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(totalAmount);
        order.setPaymentMethod(paymentMethod);
        order.setStatus("PLACED");

        Order savedOrder = orderRepository.save(order);

        for (OrderItem orderItem : orderItems) {

            orderItem.setOrder(savedOrder);
            orderItemRepository.save(orderItem);

            Product product = orderItem.getProduct();

            product.setStock(
                    product.getStock() - orderItem.getQuantity()
            );

            productRepository.save(product);
        }

        cartRepository.deleteByUserId(userId);

        return savedOrder;
    }

    public List<Order> getUserOrders(Long userId) {

        return orderRepository
                .findByUserIdOrderByCreatedAtDesc(userId);
    }
}
