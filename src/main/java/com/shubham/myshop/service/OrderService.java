package com.shubham.myshop.service;

import com.shubham.myshop.dto.*;
import com.shubham.myshop.entity.*;
import com.shubham.myshop.entity.enums.*;
import com.shubham.myshop.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.UUID;

@Service
public class OrderService {
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final CustomerOrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final PaymentRepository paymentRepository;
    private final ProductVariantRepository variantRepository;

    public OrderService(UserRepository userRepository, AddressRepository addressRepository,
                        CartRepository cartRepository, CartItemRepository cartItemRepository,
                        CustomerOrderRepository orderRepository, OrderItemRepository orderItemRepository,
                        PaymentRepository paymentRepository, ProductVariantRepository variantRepository) {
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.paymentRepository = paymentRepository;
        this.variantRepository = variantRepository;
    }

    @Transactional
    public OrderResponse checkout(Long userId, CheckoutRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
        var cartItems = cartItemRepository.findByCartId(cart.getId());
        if (cartItems.isEmpty()) throw new RuntimeException("Your cart is empty");

        Address address = null;
        if (request.deliveryMethod() == DeliveryMethod.HOME_DELIVERY) {
            if (request.addressId() == null) throw new RuntimeException("Delivery address is required");
            address = addressRepository.findByIdAndUserId(request.addressId(), userId)
                    .orElseThrow(() -> new RuntimeException("Address not found"));
        }

        BigDecimal total = BigDecimal.ZERO;
        for (CartItem item : cartItems) {
            ProductVariant variant = variantRepository.findById(item.getVariant().getId())
                    .orElseThrow(() -> new RuntimeException("Product variant not found"));
            if (variant.getStock() < item.getQuantity()) {
                throw new RuntimeException("Insufficient stock for " + variant.getProduct().getName());
            }
            total = total.add(variant.getProduct().getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity())));
        }

        CustomerOrder order = new CustomerOrder();
        order.setUser(user);
        order.setAddress(address);
        order.setOrderNumber("MG-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        order.setDeliveryMethod(request.deliveryMethod());
        order.setPaymentMethod(request.paymentMethod());
        order.setOrderStatus(OrderStatus.PLACED);
        order.setTotalAmount(total);
        order = orderRepository.save(order);

        for (CartItem item : cartItems) {
            ProductVariant variant = variantRepository.findById(item.getVariant().getId())
                    .orElseThrow(() -> new RuntimeException("Product variant not found"));
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setVariant(variant);
            orderItem.setProductName(variant.getProduct().getName());
            orderItem.setSize(variant.getSize());
            orderItem.setColor(variant.getColor());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(variant.getProduct().getPrice());
            orderItemRepository.save(orderItem);
            variant.setStock(variant.getStock() - item.getQuantity());
            variantRepository.save(variant);
        }

        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setPaymentMethod(request.paymentMethod());
        payment.setPaymentStatus(PaymentStatus.PENDING);
        payment.setAmount(total);
        paymentRepository.save(payment);

        cartItemRepository.deleteByCartId(cart.getId());

        return new OrderResponse(order.getId(), order.getOrderNumber(),
                order.getOrderStatus().name(), order.getDeliveryMethod().name(),
                order.getPaymentMethod().name(), order.getTotalAmount(), order.getCreatedAt());
    }

    public java.util.List<OrderResponse> getMyOrders(Long userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(order -> new OrderResponse(order.getId(), order.getOrderNumber(),
                        order.getOrderStatus().name(), order.getDeliveryMethod().name(),
                        order.getPaymentMethod().name(), order.getTotalAmount(), order.getCreatedAt()))
                .toList();
    }
}