package com.shubham.myshop.service;

import com.shubham.myshop.dto.*;
import com.shubham.myshop.entity.*;
import com.shubham.myshop.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AddressService {
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public AddressService(AddressRepository addressRepository, UserRepository userRepository) {
        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }

    public List<AddressResponse> getAddresses(Long userId) {
        return addressRepository.findByUserId(userId).stream().map(this::toResponse).toList();
    }

    public AddressResponse addAddress(Long userId, AddressRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Address address = new Address();
        address.setUser(user);
        address.setAddressLine(request.addressLine());
        address.setCity(request.city());
        address.setState(request.state());
        address.setPincode(request.pincode());
        address.setIsDefault(request.isDefault() != null && request.isDefault());
        return toResponse(addressRepository.save(address));
    }

    public void deleteAddress(Long userId, Long addressId) {
        Address address = addressRepository.findByIdAndUserId(addressId, userId)
                .orElseThrow(() -> new RuntimeException("Address not found"));
        addressRepository.delete(address);
    }

    private AddressResponse toResponse(Address address) {
        return new AddressResponse(address.getId(), address.getAddressLine(), address.getCity(),
                address.getState(), address.getPincode(), address.getIsDefault());
    }
}