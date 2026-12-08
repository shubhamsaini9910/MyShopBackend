package com.shubham.myshop.dto;

import java.math.BigDecimal;
import java.util.List;

public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        String categoryName,
        List<String> imageUrls
) {}