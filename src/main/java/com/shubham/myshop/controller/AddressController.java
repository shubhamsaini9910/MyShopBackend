package com.shubham.myshop.controller;

import com.shubham.myshop.dto.*;
import com.shubham.myshop.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/addresses")
@CrossOrigin(origins = "http://localhost:5173")
public class AddressController {
    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @GetMapping("/user/{userId}")
    public List<AddressResponse> getAddresses(@PathVariable Long userId) {
        return addressService.getAddresses(userId);
    }

    @PostMapping("/user/{userId}")
    @ResponseStatus(HttpStatus.CREATED)
    public AddressResponse addAddress(@PathVariable Long userId, @Valid @RequestBody AddressRequest request) {
        return addressService.addAddress(userId, request);
    }

    @DeleteMapping("/{addressId}/user/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAddress(@PathVariable Long userId, @PathVariable Long addressId) {
        addressService.deleteAddress(userId, addressId);
    }
}