package com.shubham.myshop.dto;

import jakarta.validation.constraints.NotBlank;

public record AddressRequest(
        @NotBlank String addressLine,
        @NotBlank String city,
        @NotBlank String state,
        @NotBlank String pincode,
        Boolean isDefault
) {}