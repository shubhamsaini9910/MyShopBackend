package com.shubham.myshop.dto;

public record AddressResponse(
        Long id,
        String addressLine,
        String city,
        String state,
        String pincode,
        Boolean isDefault
) {}