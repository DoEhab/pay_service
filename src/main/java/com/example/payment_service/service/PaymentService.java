package com.example.payment_service.service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.example.payment_service.dto.CreatePaymentRequest;
import com.example.payment_service.dto.PaymentResponse;
import com.example.payment_service.exception.PaymentNotFoundException;
import com.example.payment_service.model.Payment;
import com.example.payment_service.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public PaymentResponse createPayment(CreatePaymentRequest request) {
        Payment payment = paymentRepository.save(new Payment(
                request.getCustomerId(),
                request.getAmount(),
                request.getCurrency(),
                Payment.PaymentStatus.PENDING,
                Instant.now()
        ));
        return toResponse(payment);
    }

    private PaymentResponse toResponse(Payment payment) {
        return new PaymentResponse(
                payment.getAmount(),
                payment.getCreatedAt(),
                payment.getCurrency(),
                payment.getCustomerId(),
                payment.getId(),
                payment.getStatus()
        );
    }

    public PaymentResponse getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException(id));
        return toResponse(payment);
    }
}
