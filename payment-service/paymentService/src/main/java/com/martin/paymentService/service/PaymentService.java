package com.martin.paymentService.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@Service
public class PaymentService {

    private final RestTemplate restTemplate;

    public PaymentService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String processPayment(String method) {
        String cartUrl = "http://localhost:8082/cart";

        List<Map<String, Object>> cartItems;

        try {
            cartItems = restTemplate.getForObject(cartUrl, List.class);
        } catch (Exception exception) {
            return "Cart Service not available!";
        }

        if (cartItems == null || cartItems.isEmpty()) {
            return "Cart is empty!";
        }


        double total = 0;

        for (Map<String, Object> item : cartItems) {
            int quantity = (int) item.get("quantity");
            total += quantity * 100;
        }

        return "Payment Successful! Total = " + total + " using " + method;
    }
}