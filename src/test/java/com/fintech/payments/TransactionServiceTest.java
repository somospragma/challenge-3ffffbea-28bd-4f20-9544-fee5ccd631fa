package com.fintech.payments;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class TransactionServiceTest {

    @Autowired
    private PaymentService paymentService;

    @Test
    void testTransaction() {
        String result = paymentService.processPayment("Detalles de transacción");
        assertEquals("Pago procesado", result);
    }
}