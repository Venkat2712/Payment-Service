package com.product.paymentservice.configs;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Configs {
    @Value("${stripe.api.key}")
    public String stripekey;
}
