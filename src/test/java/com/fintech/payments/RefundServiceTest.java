package com.fintech.payments;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class RefundServiceTest {

    @Autowired
    private PaymentService paymentService;

    @Test
    void testRefund() {
        String result = paymentService.processPayment("Detalles de reembolso");
        assertEquals("Pago procesado", result);
    }
}