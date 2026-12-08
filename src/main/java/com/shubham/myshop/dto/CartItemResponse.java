package com.shubham.myshop.dto;

import java.math.BigDecimal;

public record CartItemResponse(
        Long cartItemId,
        Long variantId,
        String productName,
        String size,
        String color,
        Integer quantity,
        BigDecimal price,
        BigDecimal subtotal
) {}