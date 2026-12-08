package com.shubham.myshop.repository;

import com.shubham.myshop.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByOrderId(Long orderId);
    List<Payment> findByPaymentStatus(com.shubham.myshop.entity.enums.PaymentStatus paymentStatus);
}
