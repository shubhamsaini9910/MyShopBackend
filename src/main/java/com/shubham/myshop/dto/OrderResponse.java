package com.shubham.myshop.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderResponse(
        Long id,
        String orderNumber,
        String orderStatus,
        String deliveryMethod,
        String paymentMethod,
        BigDecimal totalAmount,
        LocalDateTime createdAt
) {}