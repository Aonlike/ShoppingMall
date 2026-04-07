package com.martin.paymentService.controller;

import org.springframework.web.bind.annotation.*;
import com.martin.paymentService.model.PaymentRequest;
import com.martin.paymentService.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public String pay(@RequestParam String method) {
        return service.processPayment(method);
    }
}
