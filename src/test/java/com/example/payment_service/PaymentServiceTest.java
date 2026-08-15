package com.example.payment_service;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.payment_service.dto.CreatePaymentRequest;
import com.example.payment_service.dto.PaymentResponse;
import com.example.payment_service.model.Payment;
import com.example.payment_service.repository.PaymentRepository;
import com.example.payment_service.service.PaymentService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceTest {

    @Mock
    PaymentRepository paymentRepository;

    PaymentService paymentService;

    @BeforeEach
    void setUp() {
        paymentService = new PaymentService(paymentRepository);
    }

    @Test
    void createPayment_shouldCreatePendingPayment() {

        CreatePaymentRequest request = new CreatePaymentRequest();
        request.setCustomerId("customer123");
        request.setAmount(new BigDecimal("100.00"));
        request.setCurrency("USD");

        when(paymentRepository.save(any(Payment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        PaymentResponse response = paymentService.createPayment(request);

        ArgumentCaptor<Payment> paymentCaptor =
                ArgumentCaptor.forClass(Payment.class);

        verify(paymentRepository).save(paymentCaptor.capture());

        Payment capturedPayment = paymentCaptor.getValue();

        // Verify the Payment sent to the repository
        assertEquals("customer123", capturedPayment.getCustomerId());
        assertEquals(new BigDecimal("100.00"), capturedPayment.getAmount());
        assertEquals("USD", capturedPayment.getCurrency());
        assertEquals(Payment.PaymentStatus.PENDING, capturedPayment.getStatus());

        // Verify the response returned by the service
        assertEquals("customer123", response.getCustomerId());
        assertEquals(new BigDecimal("100.00"), response.getAmount());
        assertEquals("USD", response.getCurrency());
        assertEquals(Payment.PaymentStatus.PENDING, response.getStatus());
    }

    @Test
    void getPaymentById_shouldReturnPayment_whenPaymentExists() {

    // Arrange: pretend we are looking for payment ID 1
    Long paymentId = 1L;


    Payment payment = new Payment(
            "customer123",
            new BigDecimal("100.00"),
            "USD",
            Payment.PaymentStatus.PENDING,
            null
    );

    when(paymentRepository.findById(paymentId))
            .thenReturn(Optional.of(payment));

    
    PaymentResponse response = paymentService.getPaymentById(paymentId);

    
    assertEquals("customer123", response.getCustomerId());
    assertEquals(new BigDecimal("100.00"), response.getAmount());
    assertEquals("USD", response.getCurrency());
    assertEquals(Payment.PaymentStatus.PENDING, response.getStatus());
}
}