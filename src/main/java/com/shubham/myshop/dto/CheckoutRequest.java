package com.shubham.myshop.dto;

import com.shubham.myshop.entity.enums.DeliveryMethod;
import com.shubham.myshop.entity.enums.PaymentMethod;
import jakarta.validation.constraints.NotNull;

public record CheckoutRequest(
        Long addressId,
        @NotNull DeliveryMethod deliveryMethod,
        @NotNull PaymentMethod paymentMethod
) {}