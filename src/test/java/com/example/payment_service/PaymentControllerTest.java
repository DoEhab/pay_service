package com.example.payment_service;

import java.math.BigDecimal;
import java.time.Instant;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.payment_service.controller.PaymentController;
import com.example.payment_service.dto.PaymentResponse;
import com.example.payment_service.model.Payment;
import com.example.payment_service.service.PaymentService;

import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PaymentController.class)
class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;


    @MockitoBean
    private PaymentService paymentService;

    @Test
    void getPaymentById_shouldReturnPayment_whenPaymentExists() throws Exception {

        
        PaymentResponse response = new PaymentResponse(
                new BigDecimal("100.00"),
                Instant.now(),
                "USD",
                "customer123",
                1L,
                Payment.PaymentStatus.COMPLETED
        );

     
      
        when(paymentService.getPaymentById(1L))
                .thenReturn(response);

      
        mockMvc.perform(get("/payments/1"))

                
                .andExpect(status().isOk())

                .andExpect(jsonPath("$.paymentId").value(1))

                .andExpect(jsonPath("$.customerId").value("customer123"))

                .andExpect(jsonPath("$.amount").value(100.0))

                .andExpect(jsonPath("$.currency").value("USD"))

                .andExpect(jsonPath("$.status").value("COMPLETED"));
    }
}