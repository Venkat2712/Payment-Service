package com.product.paymentservice.services;

import com.stripe.exception.StripeException;
import org.springframework.stereotype.Service;


public interface PaymentService {

    String generatePaymentGatewayLink() throws StripeException;


}
