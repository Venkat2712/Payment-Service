package com.product.paymentservice.services;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentLink;
import com.stripe.model.Price;
import com.stripe.param.PaymentLinkCreateParams;
import com.stripe.param.PriceCreateParams;
import org.springframework.stereotype.Service;

@Service
public class StripeGateway implements PaymentService {
    @Override
    public String generatePaymentGatewayLink() throws StripeException {
        Stripe.apiKey = "sk_test_51Rz0soFxK6dQkbMRscE9pPAI59JgMBd57QqZfvUx05u6LCxxtgwuoMI11rrErDzS6jeKcpWP3r1stEdU1mmRfBuU00l2aPkJjm";

        PriceCreateParams params =
                PriceCreateParams.builder()
                        .setCurrency("inr")
                        .setUnitAmount(10000L)
                        .setRecurring(
                                PriceCreateParams.Recurring.builder()
                                        .setInterval(PriceCreateParams.Recurring.Interval.MONTH)
                                        .build()
                        )
                        .setProductData(
                                PriceCreateParams.ProductData.builder().setName("Stripe PaymentGateway Service").build()
                        )
                        .build();

        Price price = Price.create(params);

        PaymentLinkCreateParams params2 =
                PaymentLinkCreateParams.builder()
                        .addLineItem(
                                PaymentLinkCreateParams.LineItem.builder()
                                        .setPrice(price.getId())
                                        .setQuantity(1L)
                                        .build()
                        )
                        .setAfterCompletion(PaymentLinkCreateParams.AfterCompletion.builder()
                                .setRedirect(
                                        PaymentLinkCreateParams.AfterCompletion.Redirect.builder()
                                                .setUrl("https://www.google.com/")
                                                .build()
                                )
                                .setType(PaymentLinkCreateParams.AfterCompletion.Type.REDIRECT)
                                .build()
                        )
                        .build();

        PaymentLink paymentLink = PaymentLink.create(params2);
    return  paymentLink.toString();
    }
}
