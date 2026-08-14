package com.example.payment_service.dto;

import java.math.BigDecimal;
import java.time.Instant;

import com.example.payment_service.model.Payment.PaymentStatus;

public class PaymentResponse {

    private Long paymentId;
    private String customerId;
    private BigDecimal amount;
    private String currency;
    private PaymentStatus status;
    private Instant createdAt;

  
    public PaymentResponse(BigDecimal amount, Instant createdAt, String currency, String customerId, Long paymentId, PaymentStatus status) {
        this.amount = amount;
        this.createdAt = createdAt;
        this.currency = currency;
        this.customerId = customerId;
        this.paymentId = paymentId;
        this.status = status;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
