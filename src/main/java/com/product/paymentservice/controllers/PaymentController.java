package com.product.paymentservice.controllers;

import com.product.paymentservice.services.PaymentService;
import com.product.paymentservice.services.StripeGateway;
import com.stripe.exception.StripeException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

    PaymentService paymentService;
    StripeGateway stripeGateway;

    public PaymentController(PaymentService paymentService, StripeGateway stripeGateway) {
        this.stripeGateway = stripeGateway;
        this.paymentService = paymentService;
    }





    @GetMapping("/processPayment")
    public String processPayment() throws StripeException {
        // Placeholder for payment processing logic
        return stripeGateway.generatePaymentGatewayLink();
    }
}
